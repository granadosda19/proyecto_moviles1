package com.example.crikrida.ui.viewmodel

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.crikrida.data.local.entity.CustomerEntity
import com.example.crikrida.data.repository.CustomerRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CustomerViewModel (private val customerRepository: CustomerRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(CustomerUiState())
    val uiState: StateFlow<CustomerUiState> = _uiState.asStateFlow()

    init {
        loadCustomers()
    }

    private fun loadCustomers() {
        viewModelScope.launch {
            val customers = customerRepository.getAll()
            _uiState.update { it.copy(customers = customers) }
        }
    }

    fun onNewCustomerClick() {
        _uiState.update {
            it.copy(
                isFormVisible = true,
                editingCustomerId = null,
                name = "",
                phone = "",
                email = "",
                address = "",
                isActive = true,
                validationError = null
            )
        }
    }

    fun onEditCustomerClick(customer: CustomerEntity) {
        _uiState.update {
            it.copy(
                isFormVisible = true,
                editingCustomerId = customer.id,
                name = customer.name,
                phone = customer.phone,
                email = customer.email,
                address = customer.address,
                isActive = customer.isActive,
                validationError = null
            )
        }
    }

    fun onFormDismiss() {
        _uiState.update {
            it.copy(
                isFormVisible = false,
                validationError = null
            )
        }
    }

    fun onNameChange(name: String) {
        _uiState.update { it.copy(name = name) }
    }

    fun onPhoneChange(phone: String) {
        _uiState.update { it.copy(phone = phone) }
    }

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun onAddressChange(address: String) {
        _uiState.update { it.copy(address = address) }
    }

    fun onIsActiveChange(isActive: Boolean) {
        _uiState.update { it.copy(isActive = isActive) }
    }

    fun saveCustomer() {

        val currentState = _uiState.value

        val validationError = when {
            currentState.name.isBlank() ->
                CustomerValidationError.NAME_REQUIRED

            currentState.email.isBlank() ->
                CustomerValidationError.EMAIL_REQUIRED

            !Patterns.EMAIL_ADDRESS.matcher(currentState.email.trim()).matches() ->
                CustomerValidationError.EMAIL_INVALID

            else -> null
        }

        if (validationError != null) {
            _uiState.update { it.copy(validationError = validationError) }
            return
        }

        viewModelScope.launch {

            val customer = CustomerEntity(
                id = currentState.editingCustomerId ?: 0,
                name = currentState.name.trim(),
                phone = currentState.phone.trim(),
                email = currentState.email.trim(),
                address = currentState.address.trim(),
                isActive = currentState.isActive
            )

            if (currentState.editingCustomerId == null) {
                customerRepository.insertCustomer(customer)
            } else {
                customerRepository.updateCustomer(customer)
            }

            _uiState.update {
                it.copy(
                    isFormVisible = false,
                    validationError = null
                )
            }

            loadCustomers()
        }
    }

    fun onDeleteCustomerClick(customer: CustomerEntity) {
        _uiState.update { it.copy(customerToDelete = customer) }
    }

    fun onDeleteDismiss() {
        _uiState.update { it.copy(customerToDelete = null) }
    }

    fun confirmDelete() {

        val customer = _uiState.value.customerToDelete ?: return

        viewModelScope.launch {
            customerRepository.deleteCustomer(customer)

            _uiState.update { it.copy(customerToDelete = null) }

            loadCustomers()
        }
    }
}
