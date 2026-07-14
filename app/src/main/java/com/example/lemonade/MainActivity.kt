package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lemonade.ui.theme.LemonadeTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                LemonadeApp()
            }
        }
    }
}


@Preview
@Composable
fun LemonadeApp() {
    LemonTreeStart(modifier = Modifier
        .fillMaxSize()
        .wrapContentSize(Alignment.Center)
    )
}

@Composable
fun LemonTreeStart(modifier: Modifier = Modifier){

    val haptic = LocalHapticFeedback.current //получение доступа к контроллеру вибрации

    var text by remember { mutableIntStateOf(R.string.tree) }
    var image by remember { mutableIntStateOf(R.drawable.tree) }
    var currentStep by remember { mutableStateOf(LemonadeStep.TREE)}
    var squeezeCount by remember {mutableIntStateOf(0)}

    Row(modifier = Modifier //верхняя плашка с названием приложения (как будто и без неё получше, но в кодлабе она была показана, поэтому сделал)
        .fillMaxSize() //заполнятся вообще всё, можно сделать fillMaxWidth, но так показалось интереснее выглядит
        .background(Color.DarkGray)
        .padding(0.dp, 60.dp),
        horizontalArrangement = Arrangement.Center,

    ) {
        Text( text = stringResource(R.string.app_name), fontSize = 26.sp, color = Color.White)
    }

    Column( // основной UI
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .border(2.dp, Color.White, RoundedCornerShape(8.dp)),

            onClick = {
                haptic.performHapticFeedback(HapticFeedbackType.LongPress) // вибрация при нажатии

                //выбор ui элементов
                when(currentStep) {
                    LemonadeStep.TREE -> {
                        currentStep = LemonadeStep.LEMON
                        squeezeCount = (2..4).random()
                    }
                    LemonadeStep.LEMON -> {
                        squeezeCount--
                        if (squeezeCount == 0) currentStep = LemonadeStep.LEMONADE
                    }
                    LemonadeStep.LEMONADE -> currentStep = LemonadeStep.GLASS
                    LemonadeStep.GLASS -> currentStep = LemonadeStep.TREE
                }
                val state = when(currentStep){
                    LemonadeStep.TREE -> UIState(R.string.tree, R.drawable.tree)
                    LemonadeStep.LEMON -> UIState(R.string.lemon, R.drawable.lemon)
                    LemonadeStep.LEMONADE -> UIState(R.string.lemonade, R.drawable.juice)
                    LemonadeStep.GLASS -> UIState(R.string.empty_glass, R.drawable.glass)
                }

                //присвоение выбранных элементов основным переменным
                text = state.text
                image = state.image
        }) {
            Image(
                painter = painterResource(image),
                contentDescription = "image",

            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        Text(text = stringResource(text), color = Color.White)

    }
}
