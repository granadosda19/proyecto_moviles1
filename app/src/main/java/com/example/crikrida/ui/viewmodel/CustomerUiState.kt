package com.example.crikrida.ui.viewmodel

import com.example.crikrida.data.local.entity.CustomerEntity

data class CustomerUiState (
    val customers: List<CustomerEntity> = emptyList(),
    val isFormVisible: Boolean = false,
    val editingCustomerId: Long? = null,
    val name: String = "",
    val phone: String = "",
    val email: String = "",
    val address: String = "",
    val isActive: Boolean = true,
    val validationError: CustomerValidationError? = null,
    val customerToDelete: CustomerEntity? = null
)

enum class CustomerValidationError {
    NAME_REQUIRED,
    EMAIL_REQUIRED,
    EMAIL_INVALID
}
