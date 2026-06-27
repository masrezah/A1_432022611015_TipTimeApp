package com.fathanrezah.tiptime

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fathanrezah.tiptime.ui.theme.TipTimeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TipTimeTheme {
                TipTimeApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TipTimeApp(modifier: Modifier = Modifier) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.app_name),
                        fontWeight = FontWeight.SemiBold,
                    )
                },
            )
        },
    ) { innerPadding ->
        TipTimeScreen(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        )
    }
}

/**
 * Stateful composable. All business-related UI state is owned here and then
 * hoisted into [TipCalculatorContent] through values and event callbacks.
 */
@Composable
fun TipTimeScreen(modifier: Modifier = Modifier) {
    var amountInput by remember { mutableStateOf("") }
    var tipInput by remember { mutableStateOf("15") }
    var roundUp by remember { mutableStateOf(false) }

    val amount = amountInput.toDecimalOrNull()
    val tipPercent = tipInput.toDecimalOrNull()

    val amountIsError = amountInput.isNotBlank() && (amount == null || amount <= 0.0)
    val tipIsError = tipInput.isNotBlank() &&
        (tipPercent == null || tipPercent !in 0.0..100.0)

    val tipAmount = if (amountIsError || tipIsError) {
        0.0
    } else {
        calculateTip(
            amount = amount ?: 0.0,
            tipPercent = tipPercent ?: 0.0,
            roundUp = roundUp,
        )
    }

    val formattedTip = remember(tipAmount) { formatRupiah(tipAmount) }

    TipCalculatorContent(
        amountInput = amountInput,
        tipInput = tipInput,
        roundUp = roundUp,
        amountIsError = amountIsError,
        tipIsError = tipIsError,
        formattedTip = formattedTip,
        onAmountChange = { newValue ->
            if (isValidDecimalInput(newValue, maxIntegerDigits = 12)) {
                amountInput = newValue
            }
        },
        onTipChange = { newValue ->
            if (isValidDecimalInput(newValue, maxIntegerDigits = 3)) {
                tipInput = newValue
            }
        },
        onRoundUpChange = { roundUp = it },
        onReset = {
            amountInput = ""
            tipInput = "15"
            roundUp = false
        },
        modifier = modifier,
    )
}

/** Stateless UI: it only renders data and forwards user events. */
@Composable
fun TipCalculatorContent(
    amountInput: String,
    tipInput: String,
    roundUp: Boolean,
    amountIsError: Boolean,
    tipIsError: Boolean,
    formattedTip: String,
    onAmountChange: (String) -> Unit,
    onTipChange: (String) -> Unit,
    onRoundUpChange: (Boolean) -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val tipFocusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 640.dp)
                .padding(horizontal = 24.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = stringResource(R.string.screen_title),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = stringResource(R.string.screen_description),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Spacer(modifier = Modifier.height(2.dp))

            OutlinedTextField(
                value = amountInput,
                onValueChange = onAmountChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("amount_input"),
                label = { Text(stringResource(R.string.bill_amount)) },
                prefix = { Text("Rp") },
                placeholder = { Text("100000") },
                supportingText = {
                    if (amountIsError) {
                        Text(stringResource(R.string.amount_error))
                    } else {
                        Text(stringResource(R.string.amount_helper))
                    }
                },
                isError = amountIsError,
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Next,
                ),
                keyboardActions = KeyboardActions(
                    onNext = { tipFocusRequester.requestFocus() },
                ),
            )

            OutlinedTextField(
                value = tipInput,
                onValueChange = onTipChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(tipFocusRequester)
                    .testTag("tip_input"),
                label = { Text(stringResource(R.string.tip_percentage)) },
                suffix = { Text("%") },
                supportingText = {
                    if (tipIsError) {
                        Text(stringResource(R.string.tip_error))
                    } else {
                        Text(stringResource(R.string.tip_helper))
                    }
                },
                isError = tipIsError,
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Done,
                ),
                keyboardActions = KeyboardActions(
                    onDone = { focusManager.clearFocus() },
                ),
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                ),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(R.string.round_up_tip),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Medium,
                        )
                        Text(
                            text = stringResource(R.string.round_up_description),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Switch(
                        checked = roundUp,
                        onCheckedChange = onRoundUpChange,
                        modifier = Modifier.testTag("round_up_switch"),
                    )
                }
            }

            HorizontalDivider()

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("tip_result_card"),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                ),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = stringResource(R.string.tip_result_label),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = formattedTip,
                        modifier = Modifier.testTag("tip_result"),
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
            ) {
                TextButton(onClick = onReset) {
                    Text(stringResource(R.string.reset))
                }
                Button(
                    onClick = { focusManager.clearFocus() },
                    enabled = !amountIsError && !tipIsError && amountInput.isNotBlank(),
                ) {
                    Text(stringResource(R.string.done))
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun TipTimePreview() {
    TipTimeTheme {
        TipCalculatorContent(
            amountInput = "150000",
            tipInput = "10",
            roundUp = true,
            amountIsError = false,
            tipIsError = false,
            formattedTip = "Rp15.000,00",
            onAmountChange = {},
            onTipChange = {},
            onRoundUpChange = {},
            onReset = {},
        )
    }
}
