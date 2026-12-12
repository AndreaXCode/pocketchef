package org.ies.tierno

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowRightAlt
import androidx.compose.material.icons.filled.ArrowRightAlt
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Mail
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxColors
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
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
    Scaffold(modifier = Modifier.fillMaxSize() .background(Color(0xFFf8f5ec))) { innerPadding ->

        //Estados que voy a necesitar
        var name by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var confirmPassword by remember { mutableStateOf("") }
        var passwordVisible by remember { mutableStateOf(false) }
        var confirmPasswordVisible by remember { mutableStateOf(false) }
        var isChecked by remember { mutableStateOf(false) } //Checkbox desactivado

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 24.dp, vertical = 8.dp)
        ) {

            //Cabecera de mi app
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Logo de mi app",
                    modifier = Modifier
                        .width(64.dp)
                        .height(64.dp),

                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.width(15.dp))

                Column {
                    //Nombre de App
                    Text(
                        text = "PocketChef",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF304D3B)
                    )

                    //Pequeña frase
                    Text(
                        text = "Tu cocina, mejor organizada",
                        fontSize = 13.sp,
                        color = Color(0xFF718176)
                    )
                }
            }

            Spacer(Modifier.height(6.dp))

            Text(
                text = "SABOREA CADA MOMENTO", fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold, color = Color(0xFFD97742), letterSpacing = 1.sp
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = "¡Empieza a cocinar!", fontSize = 28.sp,
                fontWeight = FontWeight.Bold, color = Color(0xFF304D3B)
            )


            Text(
                text = "Crea tu cuenta y organiza tu cocina",
                fontSize = 14.sp,
                color = Color(0xFF718176)
            )

            Spacer(Modifier.height(10.dp))


            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {

                //Nombre
                Text(
                    text = "Nombre",
                    color = Color(0xFF415B4B),
                    modifier = Modifier
                        .padding(bottom = 4.dp, top = 10.dp)
                        .align(Alignment.Start)
                )
                TextField(
                    value = name,
                    onValueChange = {newName -> name = newName},
                    shape = RoundedCornerShape(10.dp),
                    placeholder = { Text(text = "Tu nombre") },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Person,
                            contentDescription = "User",
                            tint = Color(0xFF6B8F71)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0XFFf8f5ec),
                        unfocusedContainerColor = Color(0xFFBCCDBF)
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                //Email
                Text(
                    text = "Correo electrónico", color = Color(0xFF415B4B),
                    modifier = Modifier
                        .padding(bottom = 4.dp, top = 5.dp)
                        .align(Alignment.Start)
                )
                TextField(
                    value = email,
                    onValueChange = {newEmail -> email = newEmail},
                    shape = RoundedCornerShape(10.dp),
                    placeholder = { Text(text = "correo@example.com") },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Mail,
                            contentDescription = "Email",
                            tint = Color(0xFF6B8F71)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0XFFf8f5ec),
                        unfocusedContainerColor = Color(0xFFCDDACF)
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                //Password
                Text(
                    text = "Contraseña",
                    color = Color(0xFF415B4B),
                    modifier = Modifier
                        .padding(bottom = 4.dp, top = 5.dp)
                        .align(Alignment.Start)
                )
                TextField(
                    value = password,
                    onValueChange = { newPassword -> password = newPassword },
                    shape = RoundedCornerShape(10.dp),
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        val image =
                            if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(imageVector = image, contentDescription = null)
                        }
                    },
                    placeholder = { Text(text = "Mínimo 8 caracteres") },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Lock,
                            contentDescription = "Pass",
                            tint = Color(0xFF6B8F71)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0XFFf8f5ec),
                        unfocusedContainerColor = Color(0xFFCDDACF)
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                //Password
                Text(
                    text = "Confirmar contraseña",
                    color = Color(0xFF415B4B),
                    modifier = Modifier
                        .padding(bottom = 4.dp, top = 5.dp)
                        .align(Alignment.Start)
                )
                TextField(
                    value = confirmPassword,
                    onValueChange = { newConfirmPassword -> confirmPassword = newConfirmPassword },
                    shape = RoundedCornerShape(10.dp),
                    visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        val image =
                            if (confirmPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                        IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                            Icon(imageVector = image, contentDescription = null)
                        }
                    },
                    placeholder = { Text(text = "Repite la contraseña") },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Lock,
                            contentDescription = "RepeatPass",
                            tint = Color(0xFF6B8F71)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0XFFf8f5ec),
                        unfocusedContainerColor = Color(0xFFCDDACF)
                    )
                )

                //CheckBox
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Checkbox(
                        checked = isChecked,
                        onCheckedChange = { isChecked = it },
                        colors = CheckboxDefaults.colors(
                            checkedColor = Color(0XFF6B8F71),
                            uncheckedColor = Color(0XFF6B8F71)
                        )
                    )

                    Text(text = "Acepto los términos y condiciones", fontSize = 14.sp)
                }
                Spacer(modifier = Modifier.height(4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Button(
                        onClick = {},
                        colors = ButtonColors(
                            containerColor = Color(0XFF6B8F71),
                            contentColor = Color.White,
                            disabledContentColor = Color.Gray,
                            disabledContainerColor = Color.Black
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(30)
                    ) {
                        Text(text = "Crear cuenta", fontSize = 18.sp)
                    }
                }



                Text(text = "o", modifier = Modifier.padding(top = 6.dp, bottom = 6.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Button(
                        onClick = {},
                        colors = ButtonColors(
                            containerColor = Color(0XFFFAF7DE),
                            contentColor = Color.Black,
                            disabledContentColor = Color.Gray,
                            disabledContainerColor = Color.Black
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp),
                        shape = RoundedCornerShape(30)
                    ) {

                        Image(painter = painterResource(id = R.drawable.img),
                            contentDescription = "Logo de Google")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Registrarme con Google", fontSize = 18.sp)
                    }
                }

                Row(modifier = Modifier.fillMaxWidth() .padding(top = 75.dp)) {
                    Text("¿Ya tienes una cuenta? Inicia sesión",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center)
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