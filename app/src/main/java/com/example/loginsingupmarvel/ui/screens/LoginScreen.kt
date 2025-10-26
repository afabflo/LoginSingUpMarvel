package com.example.loginsingupmarvel.ui.screens

import android.widget.Space
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.loginsingupmarvel.R
import com.example.loginsingupmarvel.ui.components.EmailField
import com.example.loginsingupmarvel.ui.components.PasswordField
import com.example.loginsingupmarvel.ui.components.icons.GoogleIcon
import com.example.loginsingupmarvel.ui.theme.LoginSingUpMarvelTheme
import com.example.loginsingupmarvel.ui.theme.Marvel
import com.example.loginsingupmarvel.ui.theme.colorMarvel


@Composable
fun LoginContent(modifier: Modifier = Modifier) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf(value = "")}
    var rememberMe by remember { mutableStateOf(value=false) }
    val scrollState = rememberScrollState()
    var selectUser by remember { mutableStateOf("User") }
    var notifyAlerts by remember { mutableStateOf(false) }
    var acceptTerms by remember { mutableStateOf(false) }
    Column(modifier = Modifier.fillMaxWidth().verticalScroll(scrollState)) {
        HeaderBox()
        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(R.string.welcome_back),
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
            )
            Text(
                text = stringResource(R.string.account_details),
                style = MaterialTheme.typography.titleSmall
            )
            EmailField(email, onChange = {email=it})
            PasswordField(password,onChange = {password=it})
            SelectUser(selectUser, onSelectChange = {selectUser = it})
            NotifyAccept(notifyAlerts = notifyAlerts, onCheckedChange = {notifyAlerts = it})
            AcceptTermsAccount(acceptTerms, onCheckedChange = {acceptTerms = it})
            RememberForgot(rememberMe, onChecked = {rememberMe=it}, onForgotPassword = {})
            LoginButton(onLogin = {}, onLogniGoogle = {})
            SingUp(onSingUp = {})
        }
    }
}

@Composable
fun AcceptTermsAccount(accepted : Boolean,onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier =  Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ){
        Checkbox(
            checked = accepted,
            onCheckedChange = {onCheckedChange(it)}
        )
        Text("Aceptas los terminos de la cuenta")
    }
}

@Composable
fun NotifyAccept(notifyAlerts : Boolean,onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ){
        Text("Recibir noticias y ofertas")
        Switch(
            checked = notifyAlerts,
            onCheckedChange = {onCheckedChange(it)},
            colors = SwitchDefaults.colors(MaterialTheme.colorScheme.primary,Color.White)
        )
    }
}

@Composable
fun SelectUser(selectUser : String, onSelectChange:(String)-> Unit) {
  Row(verticalAlignment = Alignment.CenterVertically) {
      RadioButton(
          selected = selectUser == "User",
          onClick = {onSelectChange("User")},
          colors = RadioButtonDefaults.colors(
              MaterialTheme.colorScheme.primary
          )
      )
      Text("User")
      Spacer(modifier = Modifier.width(16.dp))
      RadioButton(
         selected = selectUser == "Administrador",
          onClick = {onSelectChange("Administrador")},
          colors = RadioButtonDefaults.colors(MaterialTheme.colorScheme.primary)
      )
      Text("Administrador")

  }
}

@Composable
fun HeaderBox() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.marvel3),
            contentDescription = stringResource(R.string.imgMarvel),
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .background(Color(0xAA000000))
                .matchParentSize()
        )
        Text(
            text = stringResource(id = R.string.marvel),
            fontSize = 45.sp,
            color = colorMarvel,
            fontFamily = Marvel,
            fontWeight = FontWeight.Normal,
            modifier = Modifier.align(Alignment.BottomStart)
        )
    }
}

@Composable
fun SingUp(onSingUp: () -> Unit) {
    Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth().widthIn(max=360.dp).padding(bottom = 10.dp),
        verticalAlignment = Alignment.CenterVertically,) {
        Text(text = stringResource(R.string.NoAccount))
        TextButton(onClick = onSingUp) {
            Text(text = stringResource(R.string.sing_up))
        }
    }
}
@Composable fun LoginButton(onLogin:() -> Unit,onLogniGoogle:()-> Unit) {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {

        Button(
            onClick = onLogin,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF6A1B9A),
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = stringResource(R.string.login))
        }
        OutlinedButton(onClick = onLogniGoogle, modifier = Modifier.fillMaxWidth()) {
            Icon(
            imageVector = GoogleIcon(),
                contentDescription = null,
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = stringResource(R.string.login_google)
            )
        }
    }
}

@Composable
fun RememberForgot(
    rememberMe: Boolean,
    onChecked: (Boolean) -> Unit,
    onForgotPassword: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = rememberMe,
                onCheckedChange = { onChecked(it) }
            )
            Text(text = stringResource(R.string.rember_me),
                fontSize  = 12.sp)

        }

        TextButton(onClick = { onForgotPassword() }) {
            Text(text = stringResource(R.string.forgotpassword))
        }
    }
}



@Composable
fun HeaderImageText() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
            .background(colorMarvel),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(R.drawable.marvel),
            contentDescription = stringResource(R.string.imgMarvel),
            modifier = Modifier.size(200.dp).clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Text(
            text = stringResource(id = R.string.marvel),
            fontSize = 45.sp,
            color = Color.Black,
            fontFamily = Marvel,
            fontWeight = FontWeight.Normal
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LoginContentPreview() {
    LoginSingUpMarvelTheme {
        LoginContent()
    }
}

@Preview(showBackground = true)
@Composable
fun HeaderImageTextPreview() {
    HeaderImageText()
}

@Preview(showBackground = true)
@Composable
fun HeaderBoxPreview() {
    HeaderBox()
}

