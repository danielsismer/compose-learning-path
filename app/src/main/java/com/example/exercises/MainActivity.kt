package com.example.exercises

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.magnifier
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.exercises.ui.theme.ExercisesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ExercisesTheme {
                AlterTheme(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                )

            }
        }
    }
}

@Composable
fun Incrementador(modifier: Modifier = Modifier) {

    var cont by remember { mutableStateOf(0) }

    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = cont.toString(), fontSize = 40.sp
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Button(modifier = Modifier
            .height(65.dp)
            .width(200.dp), onClick = { cont++ }) {
            Text(text = "Incrementar")
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        if (cont > 0) {

            Button(modifier = Modifier
                .height(65.dp)
                .width(200.dp), onClick = { cont-- }) {
                Text(text = "Decrementar")
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

        }

        Button(modifier = Modifier
            .height(65.dp)
            .width(200.dp), onClick = { cont = 0 }) {
            Text(text = "Resetar")
        }

    }

}


@Composable
fun DinamicText(
    modifier: Modifier = Modifier
) {
    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        var text by remember { mutableStateOf(false) }

        if (text) {
            Text(
                text = "Olá, Bem vindo ao Kotlin!!!", fontSize = 30.sp, fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

        }

        Button(
            onClick = { text = !text },
            modifier = Modifier
                .height(65.dp)
                .width(200.dp),
        ) {

            Text(text = "Mostrar Mensagem")

        }

    }


}

@Composable
fun DinamicColor(modifier: Modifier = Modifier) {
    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        var color by remember { mutableStateOf(false) }

        val setColor = if (color) Color.Blue else Color.Red

        Text(
            text = "Olá Kotlin",
            fontSize = 30.sp,
            fontWeight = FontWeight.SemiBold,
            color = setColor
        )


        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = { color = !color },
            modifier = Modifier
                .height(65.dp)
                .width(200.dp),
        ) {

            Text(text = "Mudar cor")

        }

    }
}

@Composable
fun DinamicField(modifier: Modifier = Modifier) {

    var nome by remember { mutableStateOf("") }

    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Olá $nome", fontSize = 40.sp, fontWeight = FontWeight.ExtraBold
        )

        Spacer(modifier = Modifier.height(60.dp))

        TextField(value = nome,
            onValueChange = { newValue -> nome = newValue },
            label = { Text(text = "Insira seu nome: ") })
    }
}

@Composable
fun validateAge(modifier: Modifier = Modifier) {

    var idade by remember { mutableStateOf("") }

    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Olá, Seja Bem vindo", fontSize = 35.sp, fontWeight = FontWeight.Bold
        )
    }
    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        TextField(value = idade,
            onValueChange = { novaIdade -> idade = novaIdade },
            label = { Text(text = "Insira sua Idade") })


        Spacer(modifier = Modifier.height(40.dp))

        var mensagem by remember { mutableStateOf("") };

        Button(onClick = {

            val idadeConvertida = idade.toIntOrNull()

            if (idadeConvertida != null) {
                mensagem = when {
                    idadeConvertida >= 18 -> "Maior de Idade"
                    else -> "Menor de Idade"
                }
            } else {
                mensagem = "Insira um valor"
            }

        }) {
            Text(
                "Validar", fontSize = 30.sp, fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = mensagem,
            fontSize = 25.sp,
            fontWeight = FontWeight.Medium,
        )
    }

}


@Composable
fun CalculatorMath(modifier: Modifier = Modifier) {

    var firstValue by remember { mutableStateOf("") }
    var secondValue by remember { mutableStateOf("") }
    var soma by remember { mutableStateOf(0) }
    var mensagem by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf(false) }
    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceAround
        ) {

            TextField(
                value = firstValue,
                onValueChange = { newValue -> firstValue = newValue },
                label = { Text(text = "Insira um número") },
                modifier = Modifier
                    .width(150.dp)
                    .height(70.dp)
            )

            TextField(
                value = secondValue,
                onValueChange = { newValue -> secondValue = newValue },
                label = { Text(text = "Insira um número") },
                modifier = Modifier
                    .width(150.dp)
                    .height(70.dp)
            )
        }



        Spacer(modifier = Modifier.height(40.dp))

        Button(onClick = {
            resultado = !resultado
            val n1 = firstValue.toIntOrNull()
            val n2 = secondValue.toIntOrNull()
            if (n1 != null && n2 != null) {
                soma = n1 + n2;
                mensagem = ""
            } else {
                mensagem = "Por favor, digite ambos os números"
                soma = 0;
            }
        }) {
            Text(text = "Somar")
        }

        Spacer(modifier = Modifier.height(40.dp))

        if (resultado) {
            if (mensagem.isEmpty()) {
                Text(text = "Resultado: $soma")
            } else {
                Text(text = mensagem)
            }
        }


    }
}

@Composable
fun ContLimiter(modifier: Modifier = Modifier) {

    var cont by remember { mutableStateOf(0) };

    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Contador: $cont", fontSize = 50.sp, fontWeight = FontWeight.Normal
        )


        Spacer(modifier = Modifier.height(30.dp))

        if (cont < 10) {
            Button(onClick = { cont++ }) {
                Text(
                    text = "Incrementar", fontSize = 30.sp, fontWeight = FontWeight.Bold
                )
            }
        } else {
            Text(
                text = "Limite Atingido", fontSize = 30.sp, fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(50.dp))


        Button(onClick = { cont-- }) {
            Text(
                text = "Decrementar", fontSize = 30.sp, fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun generateNumber(modifier: Modifier = Modifier) {

    var numero by remember { mutableStateOf(0) }
    var mensagem by remember { mutableStateOf("") }

    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Button(onClick = { numero = (1..100).random() }) {
            Text(
                text = "Gerar Número", fontSize = 25.sp, fontWeight = FontWeight.Normal
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        var numeroConvertido = numero.toInt();

        mensagem = if (numeroConvertido % 2 == 0) "Par" else "Impár"

        if (numero != 0) {
            Text(
                text = "O número $numeroConvertido é $mensagem",
                fontSize = 40.sp,
                fontWeight = FontWeight.SemiBold
            )

        }

    }
}

@Composable
fun TelaLogin(modifier: Modifier = Modifier) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var mensagem by remember { mutableStateOf("") }
    var auth by remember { mutableStateOf(false) }

    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        TextField(
            value = email,
            onValueChange = { newEmail -> email = newEmail },
            label = { Text(text = "Enter your email:") }
        )

        Spacer(modifier = Modifier.height(40.dp))

        TextField(
            value = password,
            onValueChange = { newPassword -> password = newPassword },
            label = { Text(text = "Enter your email:") }
        )

        Spacer(modifier = Modifier.height(40.dp))


        Button(onClick = {
            mensagem = if (email == "admin" && password == "1234") {
                "Sucesseful Login"
            } else {
                "Email or Passoword are invalid"
            }
            auth = true
        }) {
            Text(
                text = "Login",
                fontSize = 30.sp
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        if (auth) {
            Text(text = mensagem)
        }
    }
}

@Composable
fun AlterTheme(modifier: Modifier = Modifier) {

    var isDarkMode by remember { mutableStateOf(false) }

    val corFundo = if (isDarkMode) Color.Black else Color.White
    val corTexto = if (isDarkMode) Color.White else Color.Black
    val corTextoBotao = if (isDarkMode) Color.Black else Color.White

    Column(
        modifier = modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .background(corFundo),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = if (isDarkMode) "Tema Escuro" else "Tema Claro",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            color = corTexto
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = { isDarkMode = !isDarkMode },
        ) {
            Text(
                text = "Mudar Tema",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = corTextoBotao
            )
        }
    }
}
