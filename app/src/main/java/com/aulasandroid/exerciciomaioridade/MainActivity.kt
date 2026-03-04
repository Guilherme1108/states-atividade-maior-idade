package com.aulasandroid.exerciciomaioridade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aulasandroid.exerciciomaioridade.ui.theme.ExercicioMaiorIdadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExercicioMaiorIdadeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ScreenMaiorIdade(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ScreenMaiorIdade(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Column() {
            Text(
                text = "Qual sua idade",
                color = Color.Blue
            )

            Text(text = "Aperte os botões para informar sua idade")
        }


        var idade by remember {
            mutableStateOf(0)
        }

        Text(text = "${idade}")

        Row(

        ) {
            Button(
                onClick = {
                    if (idade > 0) {
                        idade = idade - 1
                    }

                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue
                ),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .size(48.dp),
            ) {
                Text(
                    text = "-",
                    fontSize = 24.sp
                )
            }

            Spacer(modifier = Modifier
                .width(24.dp))

            Button(
                onClick = {
                    if (idade < 180) {
                        idade = idade + 1
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue
                ),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .size(48.dp),
            ) {
                Text(
                    text = "+",
                    fontSize = 24.sp,
                )
            }
        }

        if (idade < 18) {
            Text(text = "Você é menor de idade")
        } else {
            Text(text = "Você é maior de idade")
        }
    }
}