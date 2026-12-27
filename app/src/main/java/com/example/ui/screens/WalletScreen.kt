package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddCircleOutline
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowOutward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.WalletTransactionEntity
import com.example.ui.PsychoUiState
import com.example.ui.components.PsychoCard
import com.example.ui.components.PsychoDropdownField
import com.example.ui.components.PsychoPrimaryButton
import com.example.ui.components.PsychoTextField
import com.example.ui.components.formatInr
import com.example.ui.theme.Borderline
import com.example.ui.theme.CardDark
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LiveGreen
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.PendingAmber
import com.example.ui.theme.PureWhite
import com.example.ui.theme.ZincDim
import com.example.ui.theme.ZincMuted

@Composable
fun WalletScreen(
    state: PsychoUiState,
    onAddCoins: (amount: Int, method: String) -> Unit,
    onWithdrawCoins: (amount: Int, upiId: String) -> Unit,
    onClearError: () -> Unit
) {
    var addAmountText by remember { mutableStateOf("") }
    val paymentMethods = listOf("UPI (GPay / PhonePe / Paytm)", "Promo / Scrim Voucher")
    var selectedMethod by remember { mutableStateOf(paymentMethods.first()) }

    var withdrawAmountText by remember { mutableStateOf("") }
    var withdrawUpi by remember { mutableStateOf("") }

    val focusManager = androidx.compose.ui.platform.LocalFocusManager.current
    val presets = listOf(100, 250, 500)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header + Balance Card
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Column {
                    Text(
                        text = "WALLET",
                        style = MaterialTheme.typography.displayMedium,
                        color = PureWhite
                    )
                    Text(
                        text = "Add coins for Free Fire tournaments or request a UPI/Paytm withdrawal.",
                        style = MaterialTheme.typography.bodySmall,
                        color = ZincMuted
                    )
                }

                PsychoCard(
                    contentPadding = 18.dp,
                    borderColor = PureWhite.copy(alpha = 0.25f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(PureWhite),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MonetizationOn,
                                contentDescription = "Coins Balance",
                                tint = ObsidianBlack,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Column {
                            Text(
                                text = "BALANCE",
                                style = MaterialTheme.typography.labelSmall,
                                color = ZincMuted
                            )
                            Text(
                                text = "${formatInr(state.walletBalance)} Coins",
                                style = MaterialTheme.typography.displayMedium,
                                fontFamily = JetBrainsMonoFontFamily,
                                color = PureWhite,
                                modifier = Modifier.testTag("wallet_balance_text")
                            )
                        }
                    }
                }
            }
        }

        // Add Coins Card
        item {
            PsychoCard(contentPadding = 18.dp) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AddCircleOutline,
                            contentDescription = null,
                            tint = PureWhite,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "ADD COINS",
                            style = MaterialTheme.typography.headlineMedium,
                            color = PureWhite
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        presets.forEach { preset ->
                            Surface(
                                onClick = { addAmountText = preset.toString() },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("wallet_preset_$preset"),
                                shape = RoundedCornerShape(10.dp),
                                color = ObsidianBlack,
                                border = BorderStroke(
                                    1.dp,
                                    if (addAmountText == preset.toString()) PureWhite else Borderline
                                )
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "+$preset",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontFamily = JetBrainsMonoFontFamily,
                                        color = PureWhite,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    PsychoTextField(
                        value = addAmountText,
                        onValueChange = { addAmountText = it.filter(Char::isDigit) },
                        label = "Coins Amount",
                        placeholder = "e.g. 250",
                        mono = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.testTag("wallet_add_amount_input")
                    )

                    PsychoDropdownField(
                        label = "Payment Method",
                        selected = selectedMethod,
                        options = paymentMethods,
                        onSelect = { selectedMethod = it }
                    )

                    PsychoPrimaryButton(
                        text = "Add Coins to Wallet",
                        onClick = {
                            focusManager.clearFocus()
                            val amount = addAmountText.toIntOrNull() ?: 0
                            val methodShort = if (selectedMethod.startsWith("UPI")) "UPI" else "Promo Code"
                            onAddCoins(amount, methodShort)
                            if (amount >= 10) {
                                addAmountText = ""
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("wallet_add_submit_button")
                    )
                }
            }
        }

        // Withdraw Coins Card
        item {
            PsychoCard(contentPadding = 18.dp) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ArrowOutward,
                            contentDescription = null,
                            tint = PureWhite,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "WITHDRAW COINS",
                            style = MaterialTheme.typography.headlineMedium,
                            color = PureWhite
                        )
                    }

                    PsychoTextField(
                        value = withdrawAmountText,
                        onValueChange = {
                            withdrawAmountText = it.filter(Char::isDigit)
                            onClearError()
                        },
                        label = "Withdraw Amount (Coins)",
                        placeholder = "Min 50 coins",
                        mono = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.testTag("wallet_withdraw_amount_input")
                    )

                    PsychoTextField(
                        value = withdrawUpi,
                        onValueChange = {
                            withdrawUpi = it
                            onClearError()
                        },
                        label = "UPI ID / Payout Number",
                        placeholder = "e.g. player@ybl or 9876543210",
                        mono = true,
                        modifier = Modifier.testTag("wallet_withdraw_upi_input")
                    )

                    if (!state.walletError.isNullOrBlank()) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            color = ObsidianBlack,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.6f))
                        ) {
                            Text(
                                text = state.walletError,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                            )
                        }
                    }

                    PsychoPrimaryButton(
                        text = "Request Withdrawal",
                        onClick = {
                            focusManager.clearFocus()
                            val amount = withdrawAmountText.toIntOrNull() ?: 0
                            onWithdrawCoins(amount, withdrawUpi)
                            if (amount >= 50 && withdrawUpi.isNotBlank() && amount <= state.walletBalance) {
                                withdrawAmountText = ""
                                withdrawUpi = ""
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("wallet_withdraw_submit_button")
                    )
                }
            }
        }

        // Transaction History Header
        item {
            PsychoCard(contentPadding = 0.dp) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "TRANSACTION HISTORY",
                            style = MaterialTheme.typography.titleLarge,
                            color = PureWhite
                        )
                        Text(
                            text = "${state.transactions.size} entries",
                            style = MaterialTheme.typography.bodySmall,
                            color = ZincMuted
                        )
                    }
                    HorizontalDivider(color = Borderline)

                    if (state.transactions.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "No wallet transactions yet.",
                                style = MaterialTheme.typography.bodySmall,
                                color = ZincMuted
                            )
                        }
                    } else {
                        state.transactions.forEachIndexed { index, tx ->
                            TransactionRow(tx = tx)
                            if (index < state.transactions.lastIndex) {
                                HorizontalDivider(color = Borderline.copy(alpha = 0.6f))
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun TransactionRow(tx: WalletTransactionEntity) {
    val isCredit = tx.type == "credit"
    val statusColor = if (tx.status == "Completed") LiveGreen else PendingAmber

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(if (isCredit) PureWhite else ObsidianBlack),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (isCredit) Icons.Rounded.ArrowDownward else Icons.Rounded.ArrowUpward,
                contentDescription = if (isCredit) "Credit" else "Debit",
                tint = if (isCredit) ObsidianBlack else PureWhite,
                modifier = Modifier.size(18.dp)
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = tx.title,
                style = MaterialTheme.typography.titleSmall,
                color = PureWhite,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "${tx.method} • ${tx.dateLabel}",
                style = MaterialTheme.typography.bodySmall,
                color = ZincMuted
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = "${if (isCredit) "+" else "-"}${tx.amount} Coins",
                style = MaterialTheme.typography.titleSmall,
                fontFamily = JetBrainsMonoFontFamily,
                color = if (isCredit) PureWhite else ZincMuted,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = tx.status.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = if (tx.status == "Pending") statusColor else ZincDim
            )
        }
    }
}
