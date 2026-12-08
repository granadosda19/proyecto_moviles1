package com.example.crikrida.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.crikrida.R
import com.example.crikrida.data.local.entity.CustomerEntity
import com.example.crikrida.data.repository.CustomerRepository
import com.example.crikrida.ui.components.BrandMark
import com.example.crikrida.ui.components.GradientButton
import com.example.crikrida.ui.components.StatusChip
import com.example.crikrida.ui.components.TechBackground
import com.example.crikrida.ui.components.techFieldColors
import com.example.crikrida.ui.components.techSwitchColors
import com.example.crikrida.ui.theme.BorderGradient
import com.example.crikrida.ui.theme.BrandGradient
import com.example.crikrida.ui.theme.BrandGradientSoft
import com.example.crikrida.ui.theme.CriKriDaTheme
import com.example.crikrida.ui.theme.Cyan
import com.example.crikrida.ui.theme.Mint
import com.example.crikrida.ui.theme.Outline
import com.example.crikrida.ui.theme.Panel
import com.example.crikrida.ui.theme.PanelHigh
import com.example.crikrida.ui.theme.Rose
import com.example.crikrida.ui.theme.TextMuted
import com.example.crikrida.ui.theme.TextPrimary
import com.example.crikrida.ui.theme.Violet
import com.example.crikrida.ui.viewmodel.CustomerUiState
import com.example.crikrida.ui.viewmodel.CustomerValidationError
import com.example.crikrida.ui.viewmodel.CustomerViewModel
import com.example.crikrida.ui.viewmodel.CustomerViewModelFactory

@Composable
fun CustomerRoute(
    modifier: Modifier = Modifier,
    customerRepository: CustomerRepository,
    onLogoutClick: () -> Unit = {}
) {
    val viewModel: CustomerViewModel =
        viewModel(factory = CustomerViewModelFactory(customerRepository))
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CustomerScreen(
        modifier = modifier,
        uiState = uiState,
        onNewCustomerClick = { viewModel.onNewCustomerClick() },
        onEditCustomerClick = { viewModel.onEditCustomerClick(it) },
        onDeleteCustomerClick = { viewModel.onDeleteCustomerClick(it) },
        onNameChange = { viewModel.onNameChange(it) },
        onPhoneChange = { viewModel.onPhoneChange(it) },
        onEmailChange = { viewModel.onEmailChange(it) },
        onAddressChange = { viewModel.onAddressChange(it) },
        onIsActiveChange = { viewModel.onIsActiveChange(it) },
        onSaveClick = { viewModel.saveCustomer() },
        onFormDismiss = { viewModel.onFormDismiss() },
        onConfirmDelete = { viewModel.confirmDelete() },
        onDeleteDismiss = { viewModel.onDeleteDismiss() },
        onLogoutClick = onLogoutClick
    )
}

@Composable
fun CustomerScreen(
    modifier: Modifier = Modifier,
    uiState: CustomerUiState = CustomerUiState(),
    onNewCustomerClick: () -> Unit = {},
    onEditCustomerClick: (CustomerEntity) -> Unit = {},
    onDeleteCustomerClick: (CustomerEntity) -> Unit = {},
    onNameChange: (String) -> Unit = {},
    onPhoneChange: (String) -> Unit = {},
    onEmailChange: (String) -> Unit = {},
    onAddressChange: (String) -> Unit = {},
    onIsActiveChange: (Boolean) -> Unit = {},
    onSaveClick: () -> Unit = {},
    onFormDismiss: () -> Unit = {},
    onConfirmDelete: () -> Unit = {},
    onDeleteDismiss: () -> Unit = {},
    onLogoutClick: () -> Unit = {}
) {
    TechBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(horizontal = 16.dp)
        ) {

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BrandMark(size = 44.dp)

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.customers_panel),
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMuted
                    )

                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.headlineSmall.copy(
                            brush = BrandGradient
                        )
                    )
                }

                TextButton(
                    onClick = onLogoutClick,
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = TextMuted
                    )
                ) {
                    Text(text = stringResource(R.string.logout_button))
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    label = stringResource(R.string.customers_total),
                    value = uiState.customers.size.toString(),
                    accent = Cyan,
                    modifier = Modifier.weight(1f)
                )

                StatCard(
                    label = stringResource(R.string.customers_active),
                    value = uiState.customers.count { it.isActive }.toString(),
                    accent = Mint,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.customers_title),
                    style = MaterialTheme.typography.headlineSmall,
                    color = TextPrimary,
                    modifier = Modifier.weight(1f)
                )

                GradientButton(
                    text = stringResource(R.string.customer_add_button),
                    onClick = onNewCustomerClick,
                    height = 42.dp,
                    modifier = Modifier.width(168.dp)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            if (uiState.customers.isEmpty()) {
                EmptyState(modifier = Modifier.weight(1f))
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.customers, key = { it.id }) { customer ->
                        CustomerItem(
                            customer = customer,
                            onEditClick = { onEditCustomerClick(customer) },
                            onDeleteClick = { onDeleteCustomerClick(customer) }
                        )
                    }
                }
            }
        }
    }

    if (uiState.isFormVisible) {
        CustomerFormDialog(
            uiState = uiState,
            onNameChange = onNameChange,
            onPhoneChange = onPhoneChange,
            onEmailChange = onEmailChange,
            onAddressChange = onAddressChange,
            onIsActiveChange = onIsActiveChange,
            onSaveClick = onSaveClick,
            onDismiss = onFormDismiss
        )
    }

    uiState.customerToDelete?.let { customer ->
        AlertDialog(
            onDismissRequest = onDeleteDismiss,
            containerColor = PanelHigh,
            shape = RoundedCornerShape(24.dp),
            titleContentColor = TextPrimary,
            textContentColor = TextMuted,
            title = {
                Text(text = stringResource(R.string.customer_delete_title))
            },
            text = {
                Text(
                    text = stringResource(
                        R.string.customer_delete_message,
                        customer.name
                    )
                )
            },
            confirmButton = {
                TextButton(
                    onClick = onConfirmDelete,
                    colors = ButtonDefaults.textButtonColors(contentColor = Rose)
                ) {
                    Text(text = stringResource(R.string.customer_delete_confirm))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = onDeleteDismiss,
                    colors = ButtonDefaults.textButtonColors(contentColor = TextMuted)
                ) {
                    Text(text = stringResource(R.string.customer_cancel))
                }
            }
        )
    }
}

@Composable
private fun StatCard(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Panel.copy(alpha = 0.9f)
        ),
        border = BorderStroke(1.dp, Outline)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .width(28.dp)
                    .height(3.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(accent)
            )

            Text(
                text = value,
                style = MaterialTheme.typography.headlineLarge,
                fontFamily = FontFamily.Monospace,
                color = accent
            )

            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted
            )
        }
    }
}

@Composable
private fun EmptyState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(BrandGradientSoft)
                .border(1.dp, BorderGradient, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                tint = Cyan,
                modifier = Modifier.size(34.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.customers_empty),
            style = MaterialTheme.typography.titleMedium,
            color = TextPrimary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = stringResource(R.string.customers_empty_hint),
            style = MaterialTheme.typography.bodyMedium,
            color = TextMuted,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun CustomerItem(
    customer: CustomerEntity,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Panel.copy(alpha = 0.92f)
        ),
        border = BorderStroke(1.dp, Outline)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(BrandGradientSoft)
                        .border(1.dp, BorderGradient, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = customer.name.trim().take(1).uppercase(),
                        style = MaterialTheme.typography.titleMedium,
                        color = Cyan
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = customer.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )

                    Text(
                        text = customer.email,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextMuted
                    )
                }

                StatusChip(isActive = customer.isActive)
            }

            if (customer.phone.isNotBlank()) {
                InfoLine(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Phone,
                            contentDescription = null,
                            tint = Violet,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    text = customer.phone
                )
            }

            if (customer.address.isNotBlank()) {
                InfoLine(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = Violet,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    text = customer.address
                )
            }

            HorizontalDivider(color = Outline)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(
                    onClick = onEditClick,
                    colors = ButtonDefaults.textButtonColors(contentColor = Cyan)
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(text = stringResource(R.string.customer_edit_button))
                }

                TextButton(
                    onClick = onDeleteClick,
                    colors = ButtonDefaults.textButtonColors(contentColor = Rose)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(text = stringResource(R.string.customer_delete_button))
                }
            }
        }
    }
}

@Composable
private fun InfoLine(
    icon: @Composable () -> Unit,
    text: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        icon()

        Spacer(modifier = Modifier.width(10.dp))

        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = TextPrimary
        )
    }
}

@Composable
private fun CustomerFormDialog(
    uiState: CustomerUiState,
    onNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onAddressChange: (String) -> Unit,
    onIsActiveChange: (Boolean) -> Unit,
    onSaveClick: () -> Unit,
    onDismiss: () -> Unit
) {
    val validationMessage = when (uiState.validationError) {
        CustomerValidationError.NAME_REQUIRED ->
            stringResource(R.string.customer_name_required)

        CustomerValidationError.EMAIL_REQUIRED ->
            stringResource(R.string.customer_email_required)

        CustomerValidationError.EMAIL_INVALID ->
            stringResource(R.string.customer_email_invalid)

        null -> null
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = PanelHigh,
        shape = RoundedCornerShape(24.dp),
        titleContentColor = TextPrimary,
        textContentColor = TextPrimary,
        title = {
            Text(
                text = if (uiState.editingCustomerId == null) {
                    stringResource(R.string.customer_form_title_new)
                } else {
                    stringResource(R.string.customer_form_title_edit)
                }
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                OutlinedTextField(
                    value = uiState.name,
                    onValueChange = onNameChange,
                    label = { Text(text = stringResource(R.string.customer_name_label)) },
                    colors = techFieldColors(),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )

                OutlinedTextField(
                    value = uiState.phone,
                    onValueChange = onPhoneChange,
                    label = { Text(text = stringResource(R.string.customer_phone_label)) },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Phone
                    ),
                    colors = techFieldColors(),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )

                OutlinedTextField(
                    value = uiState.email,
                    onValueChange = onEmailChange,
                    label = { Text(text = stringResource(R.string.customer_email_label)) },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email
                    ),
                    colors = techFieldColors(),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )

                OutlinedTextField(
                    value = uiState.address,
                    onValueChange = onAddressChange,
                    label = { Text(text = stringResource(R.string.customer_address_label)) },
                    colors = techFieldColors(),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.customer_active_label),
                        color = TextPrimary
                    )

                    Switch(
                        checked = uiState.isActive,
                        onCheckedChange = onIsActiveChange,
                        colors = techSwitchColors()
                    )
                }

                if (validationMessage != null) {
                    Text(
                        text = validationMessage,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        },
        confirmButton = {
            GradientButton(
                text = stringResource(R.string.customer_save),
                onClick = onSaveClick,
                height = 42.dp,
                modifier = Modifier.width(112.dp)
            )
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                colors = ButtonDefaults.textButtonColors(contentColor = TextMuted)
            ) {
                Text(text = stringResource(R.string.customer_cancel))
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun CustomerScreenPreview() {

    CriKriDaTheme {
        CustomerScreen(
            uiState = CustomerUiState(
                customers = listOf(
                    CustomerEntity(
                        id = 1,
                        name = "Cliente de ejemplo",
                        phone = "8888-0000",
                        email = "cliente@ejemplo.com",
                        address = "San Carlos, Alajuela"
                    )
                )
            )
        )
    }
}
