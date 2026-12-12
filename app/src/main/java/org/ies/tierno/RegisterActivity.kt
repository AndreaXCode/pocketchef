package org.ies.tierno

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Mail
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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

class RegisterActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PocketChefTheme {
                RegisterContent()
            }
        }
    }
}

@Composable
fun RegisterContent() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

        //Estados que voy a necesitar
        var password by remember { mutableStateOf("") }
        var confirmPassword by remember { mutableStateOf("") }
        var passwordVisible by remember { mutableStateOf(false) }
        var confirmPasswordVisible by remember { mutableStateOf(false) }
        var isChecked by remember { mutableStateOf(false) } //Checkbox desactivado

        Column(modifier = Modifier
            .padding(innerPadding)
            .padding(horizontal = 24.dp, vertical = 18.dp)) {

            //Cabecera de mi marca
            Row(verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 15.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Logo de mi app",
                    modifier = Modifier
                        .width(80.dp)
                        .height(80.dp),

                    contentScale = ContentScale.Crop)

                Spacer(modifier = Modifier.width(20.dp))

                Column {
                    //Nombre de App
                    Text(text = "PocketChef", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF304D3B))

                    //Pequeña frase
                    Text(text = "Tu cocina, mejor organizada", fontSize = 13.sp, color = Color(0xFF718176))
                }
            }

            Spacer(Modifier.height(10.dp))

            Text(text = "SABOREA CADA MOMENTO", fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold, color = Color(0xFFD97742), letterSpacing = 1.sp)

            Spacer(Modifier.height(8.dp))

            Text(text = "¡Empieza a cocinar!", fontSize = 28.sp,
                fontWeight = FontWeight.Bold, color = Color(0xFF304D3B))

            Spacer(Modifier.height(4.dp))

            Text(text = "Crea tu cuenta y organiza tu cocina", fontSize = 14.sp, color = Color(0xFF718176))

            Spacer(Modifier.height(20.dp))


            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {

                //Nombre
                Text(text = "Nombre", color = Color(0xFF415B4B), modifier = Modifier.padding(bottom = 8.dp) .align(Alignment.Start))
                TextField(value = "", onValueChange = {}, placeholder = {Text(text ="Tu nombre")},
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Person,
                            contentDescription = "User",
                            tint = Color(0xFF6B8F71)
                        )
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                //Email
                Text(text = "Correo electrónico", color = Color(0xFF415B4B),
                    modifier = Modifier.padding(bottom = 8.dp) .align(Alignment.Start))
                TextField(value = "", onValueChange = {}, placeholder = {Text(text ="correo@example.com")},
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Mail,
                            contentDescription = "Email",
                            tint = Color(0xFF6B8F71)
                        )
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                //Password
                Text(text = "Contraseña", color = Color(0xFF415B4B), modifier = Modifier.padding(bottom = 8.dp) .align(Alignment.Start))
                TextField(
                    value = password,
                    onValueChange = {newPassword -> password = newPassword},
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        val image = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                        IconButton(onClick = {passwordVisible = !passwordVisible}) {
                            Icon(imageVector = image, contentDescription = null)
                        }
                    },
                    placeholder = {Text(text ="Mínimo 8 caracteres")},
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Lock,
                            contentDescription = "Pass",
                            tint = Color(0xFF6B8F71)
                        )
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                //Password
                Text(text = "Confirmar contraseña", color = Color(0xFF415B4B), modifier = Modifier.padding(bottom = 8.dp) .align(Alignment.Start))
                TextField(
                    value = confirmPassword,
                    onValueChange = {newConfirmPassword -> confirmPassword = newConfirmPassword},
                    visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        val image = if (confirmPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                        IconButton(onClick = {confirmPasswordVisible = !confirmPasswordVisible}) {
                            Icon(imageVector = image, contentDescription = null)
                        }
                    },
                    placeholder = {Text(text ="Repite la contraseña")},
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Lock,
                            contentDescription = "RepeatPass",
                            tint = Color(0xFF6B8F71)
                        )
                    }
                )

                //CheckBox
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    Checkbox(
                        checked = isChecked,
                        onCheckedChange = {isChecked = it}
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "Acepto los términos y condiciones")
                }



            }









        }

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview3() {
    PocketChefTheme {
        RegisterContent()
    }
}