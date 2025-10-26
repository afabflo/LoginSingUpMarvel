package com.example.loginsingupmarvel.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.loginsingupmarvel.R
import com.example.loginsingupmarvel.ui.components.icons.EmailIcon

@Composable
fun EmailField(email: String, onChange: (String) -> Unit) {

    var isError by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = email,
        onValueChange = {
            onChange(it)
            // Validamos formato email SOLO aquí dentro
            isError = !android.util.Patterns.EMAIL_ADDRESS.matcher(it).matches()
        },
        label = { Text(text = stringResource(id = R.string.email_address)) },
        singleLine = true,
        modifier = Modifier
            .sizeIn(maxWidth = 488.dp)
            .fillMaxWidth(),
        leadingIcon = {
            Icon(
                imageVector = EmailIcon(),
                contentDescription = "Icono Email",
                tint = MaterialTheme.colorScheme.primary
            )
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Email
        ),
        isError = isError,
        trailingIcon ={ if(isError)
            Icon(
                Icons.Default.ErrorOutline,
                contentDescription = stringResource(R.string.email_format_error),
            )
                      },
        /*
        supportingText = {
            if(isError)
                Text(text = stringResource(R.string.email_format_error))
        },
*/


        supportingText = {
            if (isError) {
                Text(
                    text = "Introduce un correo válido",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun EmailFieldPreview() {
    EmailField("al.aitor.fabian.flores@iesporta.org", onChange = {})
}
