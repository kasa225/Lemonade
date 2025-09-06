package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                Surface (
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LemonadeGreeting(

                        text1 = stringResource(id = R.string.text1),
                        text2 = stringResource(id = R.string.text2),
                        text3 = stringResource(id = R.string.text3),
                        text4 = stringResource(id = R.string.text4)
                    )

                }
            }
        }
    }
}
@Composable
fun LemonadeGreeting( modifier: Modifier = Modifier, text1: String, text2: String, text3: String, text4: String) {
    var step by remember { mutableIntStateOf(1) }

    var squeezeCount by remember { mutableIntStateOf(0)  }
    var squeezeDone by remember { mutableIntStateOf(0) }

    val image = when (step) {
        1 -> R.drawable.lemon_tree
        2 -> R.drawable.lemon_squeeze
        3 -> R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    }

    val text = when (step) {
        1 -> R.string.text1
        2 -> R.string.text2
        3 -> R.string.text3
        else -> R.string.text4
    }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(id = text),
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            modifier = Modifier

        ) {
            Image(
                painter = painterResource(id = image),
                contentDescription = stringResource(id = text),
                modifier = Modifier
                    .size(200.dp)
                    .padding(16.dp)
                    .clickable {
                        when (step) {
                            1 -> {
                                step = 2
                                squeezeCount = Random.nextInt(2, 5) // entre 2 et 4
                                squeezeDone = 0
                            }
                            2 -> {
                                squeezeDone++
                                if (squeezeDone >= squeezeCount) {
                                    step = 3
                                }
                            }
                            3 -> step = 4
                            4 -> step = 1
                        }
                    }
            )
        }
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LemonadeTheme {
        LemonadeGreeting(

            text1 = stringResource(id = R.string.text1),
            text2 = stringResource(id = R.string.text2),
            text3 = stringResource(id = R.string.text3),
            text4 = stringResource(id = R.string.text4)
        )
    }
}