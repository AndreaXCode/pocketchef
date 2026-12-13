package org.ies.tierno

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Mail
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Button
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
    Scaffold(modifier = Modifier.fillMaxSize(), containerColor = Color(0xFFf8f5ec)) { innerPadding ->

        //Estados que voy a necesitar para guardar los datos del formulario
        var name by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var confirmPassword by remember { mutableStateOf("") }
        var passwordVisible by remember { mutableStateOf(false) }
        var confirmPasswordVisible by remember { mutableStateOf(false) }
        var isChecked by remember { mutableStateOf(false) } //Checkbox desactivado

        //Columna principal, con scroll vertical
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp, vertical = 8.dp)
                .verticalScroll(rememberScrollState())
        ) {

            //Cabecera de mi app
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Logo de mi app",
                    modifier = Modifier
                        .width(90.dp)
                        .height(90.dp),

                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.width(15.dp))

                Column {

                    Row {
                        Text(
                            text = "Pocket",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF304D3B)
                        )

                        Text(text = "Chef",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFD97742))
                    }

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


            //Formulario con todos los campos
            Column(Modifier.fillMaxWidth() .weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {

                Text(
                    text = "Nombre completo",
                    color = Color(0xFF415B4B),
                    modifier = Modifier
                        .padding(bottom = 4.dp, top = 10.dp)
                        .align(Alignment.Start)
                )
                TextField(
                    value = name,
                    onValueChange = {newName -> name = newName},
                    shape = RoundedCornerShape(10.dp),
                    placeholder = { Text(text = "Nombre completo") },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Person,
                            contentDescription = "User",
                            tint = Color(0xFF6B8F71)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFE6EDE7),
                        unfocusedContainerColor = Color(0xFFCDDACF)
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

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
                        focusedContainerColor = Color(0xFFE6EDE7),
                        unfocusedContainerColor = Color(0xFFCDDACF)
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                //Password, con boton del ojito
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
                        focusedContainerColor = Color(0xFFE6EDE7),
                        unfocusedContainerColor = Color(0xFFCDDACF)
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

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
                        focusedContainerColor = Color(0xFFE6EDE7),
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

                    //Dividí el texto para dar estilo solo a una parte
                    Row() {
                        Text(text = "Acepto los ", fontSize = 12.sp)
                        Text(text = "términos y condiciones", fontWeight = FontWeight.Bold,fontSize = 12.sp, color = Color(0XFF6B8F71))
                    }

                }
                Spacer(modifier = Modifier.height(4.dp))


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
                    Text(text = "Crear cuenta", fontSize = 18.sp)
                }


                Text(text = "o", modifier = Modifier.padding(top = 6.dp, bottom = 6.dp))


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
                    Text(text = "Registrarme con Google", fontSize = 16.sp)
                }

                Spacer(modifier = Modifier.weight(1f))

                Row (modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center) {
                    Text("¿Ya tienes una cuenta? ")
                    Text("Inicia sesión", fontWeight = FontWeight.Bold, color = Color(0xFFD97742))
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