package com.example.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app.ui.theme.AppTheme

val DarkBackground = Color(0xFF121212)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(DarkBackground)
                            .padding(innerPadding)
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Foto()
                        Perfil()
                        Cargo()
                        Contato()
                        Social()
                    }
                }
            }
        }
    }
}

@Composable
fun Foto(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = R.drawable.supervegeta),
        contentDescription = stringResource(id = R.string.supervegeta),
        modifier = modifier
            .size(180.dp)
            .clip(CircleShape),
        contentScale = ContentScale.Crop
    )
}

@Composable
fun Perfil(modifier: Modifier = Modifier) {
    Text(
        text = "Super Vegeta",
        color = Color(0xFFFF5252),
        fontSize = 26.sp,
        fontWeight = FontWeight.Bold,
        modifier = modifier.padding(top = 16.dp)
    )
}

@Composable
fun Cargo(modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(horizontal = 20.dp, vertical = 10.dp)
    ) {
        Text(
            text = "Descrição",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = Color.White
        )
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = "Príncipe dos Saiyajins, maior guerreiro do universo agora na área de Desenvolvimento de Software. Agende uma reunião agora.",
            textAlign = TextAlign.Center,
            fontSize = 15.sp,
            color = Color.White
        )
    }
}

@Composable
fun Contato(modifier: Modifier = Modifier) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.padding(10.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.w),
            contentDescription = stringResource(id = R.string.wazap),
            modifier = Modifier.size(40.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = "Whatsapp: +55 19 4002-8922",
            fontSize = 16.sp,
            color = Color.White
        )
    }
}

@Composable
fun Social(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 15.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.i),
                contentDescription = stringResource(id = R.string.instagram),
                modifier = Modifier.size(40.dp)
            )
            Text(text = "@Vegeta", color = Color.White, fontSize = 14.sp)
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.y),
                contentDescription = stringResource(id = R.string.youtube),
                modifier = Modifier.size(40.dp)
            )
            Text(text = "UR · SayajinGoat", color = Color.White, fontSize = 14.sp)
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.x),
                contentDescription = stringResource(id = R.string.ekis),
                modifier = Modifier.size(40.dp)
            )
            Text(text = "@PrinceOfSaiyans", color = Color.White, fontSize = 14.sp)
        }
    }
}