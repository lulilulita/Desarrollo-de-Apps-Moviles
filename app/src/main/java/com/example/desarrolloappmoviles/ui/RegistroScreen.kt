package com.example.desarrolloappmoviles.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.desarrolloappmoviles.R
import com.example.desarrolloappmoviles.viewmodel.RegistroViewModel
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Alignment
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.Row
@Composable
fun RegistroScreen(
    viewModel: RegistroViewModel,
    volverLogin: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primary,
            shape = MaterialTheme.shapes.large
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.secondary,
                    shape = CircleShape
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_launcher_foreground),
                        contentDescription = "Ícono de CuidApp",
                        modifier = Modifier.padding(8.dp).size(38.dp)
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        "Únete a CuidApp",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Participa en el cuidado de tu comunidad.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text("Crea tu cuenta", style = MaterialTheme.typography.headlineSmall)
            Text(
                "Completa tus datos para reportar situaciones y consultar su seguimiento.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        OutlinedTextField(
            enabled = !viewModel.cargando,
            value = viewModel.nombre,
            onValueChange = {
                viewModel.nombre = it
                viewModel.errorNombre = ""
                viewModel.mensaje = ""
            },
            label = { Text("Nombre") },
            leadingIcon = {
                Icon(Icons.Filled.Person, contentDescription = "Nombre")
            },
            isError = viewModel.errorNombre.isNotEmpty(),
            // Nombre
            supportingText = {if (viewModel.errorNombre.isNotEmpty()) Text(viewModel.errorNombre) },
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            enabled = !viewModel.cargando,
            value = viewModel.apellido,
            onValueChange = {
                viewModel.apellido = it
                viewModel.errorApellido = ""
                viewModel.mensaje = ""
            },
            label = { Text("Apellido") },
            leadingIcon = {
                Icon(Icons.Filled.Person, contentDescription = "Apellido")
            },
            isError = viewModel.errorApellido.isNotEmpty(),
            // Apellido
            supportingText = {if (viewModel.errorApellido.isNotEmpty()) Text(viewModel.errorApellido) },
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            enabled = !viewModel.cargando,
            value = viewModel.correo,
            onValueChange = {
                viewModel.correo = it
                viewModel.errorCorreo = ""
                viewModel.mensaje = ""
            },
            label = { Text("Correo electrónico") },
            placeholder = { Text("usuario@ejemplo.com") },
            leadingIcon = {
                Icon(Icons.Filled.Email, contentDescription = "Correo electrónico")
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            isError = viewModel.errorCorreo.isNotEmpty(),
            // Correo
            supportingText = {if (viewModel.errorCorreo.isNotEmpty()) Text(viewModel.errorCorreo) },
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            enabled = !viewModel.cargando,
            value = viewModel.contrasena,
            onValueChange = {
                viewModel.contrasena = it
                viewModel.errorContrasena = ""
                viewModel.errorConfirmacion = ""
                viewModel.mensaje = ""
            },
            label = { Text("Contraseña") },
            leadingIcon = {
                Icon(Icons.Filled.Lock, contentDescription = "Contraseña")
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            visualTransformation = PasswordVisualTransformation(),
            isError = viewModel.errorContrasena.isNotEmpty(),
            // Contraseña
            supportingText = {if (viewModel.errorContrasena.isNotEmpty()) {
                    Text(viewModel.errorContrasena)
                } else {Text("Usa al menos 6 caracteres.")}},
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            enabled = !viewModel.cargando,
            value = viewModel.confirmarContrasena,
            onValueChange = {
                viewModel.confirmarContrasena = it
                viewModel.errorConfirmacion = ""
                viewModel.mensaje = ""
            },
            label = { Text("Confirmar contraseña") },
            leadingIcon = {
                Icon(Icons.Filled.Lock, contentDescription = "Confirmar contraseña")
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            visualTransformation = PasswordVisualTransformation(),
            isError = viewModel.errorConfirmacion.isNotEmpty(),
            // Confirmación
            supportingText = {if (viewModel.errorConfirmacion.isNotEmpty()) Text(viewModel.errorConfirmacion)},
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { viewModel.validarRegistro() },
            enabled = !viewModel.cargando,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
        ) {
            if (viewModel.cargando) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.dp,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            } else {
                Text(
                    "Crear cuenta",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }

        AnimatedVisibility(visible = viewModel.mensaje.isNotEmpty()) {
            Text(
                text = viewModel.mensaje,
                color = if (viewModel.registroExitoso) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.error
                }
            )
        }

        TextButton(
            onClick = volverLogin,
            enabled = !viewModel.cargando,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("¿Ya tienes cuenta? Inicia sesión")
        }
    }
}
