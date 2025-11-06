package com.bul.calculationtests

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bul.calculationtests.models.CardModels
import com.bul.calculationtests.ui.theme.CalculationTestsTheme
import com.bul.calculationtests.ui.theme.TestCard
import com.bul.calculationtests.viewModel.MainViewModel
import java.lang.System

class MainActivity : ComponentActivity() {

    private val viewModel = MainViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculationTestsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    if (viewModel.gameCompleted) {
                        ResultsScreen(
                            viewModel = viewModel,
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        MainScreen(
                            viewModel = viewModel,
                            modifier = Modifier.padding(innerPadding))
                    }
                }
            }
        }
    }
}



@Composable
fun MainScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState()) //LazyColumn для динамического вывода
    ) {
        viewModel.cards.forEachIndexed { index, card ->
            if ( index < viewModel.unlockedCardCount){
                val card = viewModel.cards[index]
                val userAnswer = viewModel.getUserAnswer(index)
                val isLocked = viewModel.isCardLocked(index)
                val cardColor = viewModel.getCardColor(index)

                TestCard(
                    card = card,
                    userValue = userAnswer,
                    isLocked = isLocked,
                    modifier = Modifier.padding(8.dp),
                    background = cardColor,
                    onUserInput = { viewModel.updateUserAnswer(index, it) },
                    onCheckResult = { viewModel.checkResult(index) }
                )
            }
        }
    }
}
@Composable
fun ResultsScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val correctAnswers = viewModel.correctAnswersCount
    val incorrectAnswers = viewModel.incorrectAnswersCount

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp, 0.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.game_end),
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = stringResource(R.string.result, correctAnswers, incorrectAnswers),
            fontSize = 24.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(top = 16.dp)
        )
        OutlinedButton(
            onClick = { viewModel.generateCards(5) },
            modifier = Modifier.padding(top = 24.dp)
        ) {
            Text(stringResource(R.string.newGame), fontSize = 18.sp)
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