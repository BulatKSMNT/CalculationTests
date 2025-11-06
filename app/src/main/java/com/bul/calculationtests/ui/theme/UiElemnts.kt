package com.bul.calculationtests.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bul.calculationtests.R
import com.bul.calculationtests.models.CardModels
@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun TestCard(
    card: CardModels,
    userValue: String,
    isLocked: Boolean = false,
    modifier: Modifier = Modifier,
    background: Color = Color.Unspecified,
    onUserInput: (String)->Unit = {},
    onCheckResult: ()->Unit = {},
){
    val focusRequester = FocusRequester()
    val keyboardController = LocalSoftwareKeyboardController.current

    fun formatNumber(number: Int): String {
        return if (number < 0) "($number)" else number.toString()
    }

    val task = "${formatNumber(card.op1)} ${card.operation.symbol} ${formatNumber(card.op2)} = "
    OutlinedCard(
        colors = CardDefaults.outlinedCardColors(
            containerColor = background
        )

    ) {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
            ) {
                //val dynamicFontSize = if (maxWidth < 400.dp) 24.sp else 36.sp
                Text(
                    text = task,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Blue,
                    textAlign = TextAlign.End,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.weight(6f)
                )
                Spacer(modifier = Modifier.width(1.dp))
                OutlinedTextField(
                    value = userValue,
                    onValueChange = onUserInput,
                    modifier = Modifier
                        .weight(4f),
                    textStyle = TextStyle(
                        color = Color.Black,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                    ),
                    singleLine = true,
                    enabled = !isLocked
                )
            }

            /*OutlinedIconButton(
                onClick = onCheckResult,
                modifier = androidx.compose.ui.Modifier.requiredSize(64.dp),
                colors = IconButtonDefaults.iconButtonColors(
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Icon(
                    painter = painterResource(R.drawable.baseline_done_outline_48),
                    stringResource(R.string.answer_button),
                )
            }*/
            if (!isLocked) {
                OutlinedIconButton(
                    onClick = {
                        onCheckResult()
                        },
                    modifier = Modifier.requiredSize(64.dp),
                    colors = IconButtonDefaults.iconButtonColors(
                        contentColor = MaterialTheme.colorScheme.onPrimary,
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_done_outline_48),
                        contentDescription = stringResource(R.string.answer_button),
                    )
                }
            } else {

                OutlinedIconButton(
                    onClick = {},
                    modifier = Modifier.requiredSize(64.dp),
                    colors = IconButtonDefaults.iconButtonColors(
                        contentColor = MaterialTheme.colorScheme.onSecondary,
                        containerColor = MaterialTheme.colorScheme.secondary
                    )
                ) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_do_not_disturb_alt_48),
                        contentDescription = "New card",
                    )
                }
            }
        }
    }
}



@Preview
@Composable
fun TestCardPreview(){
    CalculationTestsTheme {
        TestCard(
            CardModels(System.nanoTime()),
            userValue = "")
    }
}