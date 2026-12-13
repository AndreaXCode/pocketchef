package org.ies.tierno

import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Mail
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.ies.tierno.ui.theme.PocketChefTheme

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PocketChefTheme {
                LoginContent()
            }
        }
    }
}

@Composable
fun LoginContent() {

    Scaffold(modifier = Modifier.fillMaxSize(), containerColor = Color(0xFFf8f5ec)) { innerPadding ->

        //Estados
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var passwordVisible by remember { mutableStateOf(false) }

        //fillMaxSize me permite ocupar todx el alto del movil, da igual el tamaño
        //Permito deslizar mi contenido con verticalScroll
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(horizontal = 20.dp, vertical = 8.dp)
            .verticalScroll(rememberScrollState())
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Logo de mi app",
                    modifier = Modifier
                        .width(90.dp)
                        .height(90.dp),
                    contentScale = ContentScale.Crop)

                Spacer(Modifier.width(15.dp))

                Column() {
                    Text(text = "PocketChef",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF304D3B))

                    Text(text = "Tu cocina, mejor organizada",
                        fontSize = 13.sp,
                        color = Color(0xFF718176))
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text("SABOREA CADA MOMENTO", fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold, color = Color(0xFFD97742), letterSpacing = 1.sp)

            Spacer(modifier = Modifier.height(6.dp))

            Text(text = "¡Bienvenido de nuevo!", fontSize = 28.sp,
                fontWeight = FontWeight.Bold, color = Color(0xFF304D3B))

            Text(text = "Organiza tus recetas y planifica tu semana",
                fontSize = 14.sp, color = Color(0xFF718176))


            Spacer(Modifier.height(10.dp))

            //Formulario de inicio de sesión
            //Uso weight(1f) para estirar la column y que ocupe todx el espacio vertical disponible
            Column(modifier = Modifier.fillMaxWidth() .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally) {

                Text("Correo electrónico", color = Color(0xFF415B4B),
                    modifier = Modifier
                        .padding(bottom = 4.dp, top = 10.dp)
                        .align(Alignment.Start)) //Alineo el texto a la izquierda

                TextField(
                    value = email,
                    onValueChange = {newEmail -> email = newEmail},
                    placeholder = {Text(text = "correo@example.com")},
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Mail,
                            contentDescription = "Email",
                            tint = Color(0xFF6B8F71)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFE6EDE7),
                        unfocusedContainerColor = Color(0xFFCDDACF)
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text("Contraseña", color = Color(0xFF415B4B),
                    modifier = Modifier
                        .padding(bottom = 4.dp, top = 10.dp)
                        .align(Alignment.Start))

                TextField(
                    value = password,
                    onValueChange = {newPassword -> password = newPassword},
                    placeholder = {Text(text = "Introduce tu contraseña")},
                    shape = RoundedCornerShape(10.dp),
                    //Muestra u oculta los caracteres de la pass según el estado de passwordVisible, uso un icon
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        val image = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(imageVector = image, contentDescription = null)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Lock,
                            contentDescription = "Pass",
                            tint = Color(0xFF6B8F71)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFE6EDE7),
                        unfocusedContainerColor = Color(0xFFCDDACF)
                    )
                )

                Row(horizontalArrangement = Arrangement.End,
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.Start)
                        .padding(vertical = 10.dp)) {

                    Text(text = "¿Has olvidado tu contraseña?",
                        fontSize = 13.sp, fontWeight = FontWeight.Bold,
                        color = Color(0XFF6B8F71))
                }

                Spacer(modifier = Modifier.height(6.dp))


                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0XFF6B8F71),
                        contentColor = Color.White,
                        disabledContentColor = Color.Gray,
                        disabledContainerColor = Color.Black
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(15.dp)
                ) {
                    Text(text = "Iniciar sesión", fontSize = 18.sp)
                }


                Text(text = "o", textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 6.dp, bottom = 6.dp))

                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE0DCD1),
                        contentColor = Color.Black,
                        disabledContentColor = Color.Gray,
                        disabledContainerColor = Color.Black
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp),
                    shape = RoundedCornerShape(15.dp)
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.img),
                        contentDescription = "Logo de Google"
                    )
                    Spacer(modifier = Modifier.width(8.dp))

                    Text(text = "Continuar con Google", fontSize = 16.sp)
                }

                //Importante, empujo el texto hacia abajo. Se ajusta dependiendo del tamaño
                Spacer(modifier = Modifier.weight(1f))

                Row (modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                    Text(text = "¿No tienes una cuenta? ")
                    Text(text = "Regístrate", fontWeight = FontWeight.Bold, color = Color(0xFFD97742))
                }


            }

        }

    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    PocketChefTheme {
        LoginContent()
    }
}