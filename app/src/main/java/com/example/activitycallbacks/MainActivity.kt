package com.example.activitycallbacks

import android.os.Bundle
import android.view.Gravity
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.activitycallbacks.ui.theme.MyApplicationTheme // 🔹 Corrige esta importación

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    // Variables de estado
                    var firstName by rememberSaveable { mutableStateOf("") }
                    var lastName by rememberSaveable { mutableStateOf("") }
                    var fullName by rememberSaveable { mutableStateOf("") }

                    // Textos desde strings.xml
                    val welcomeMessage = stringResource(id = R.string.welcome_to_the_app)
                    val enterNameErrorMessage = stringResource(id = R.string.please_enter_a_name)

                    // Contexto para el Toast
                    val context = LocalContext.current

                    // Layout principal
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Campo de texto: Nombre
                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth(),
                            value = firstName,
                            onValueChange = { firstName = it },
                            label = {
                                Text(text = stringResource(id = R.string.first_name))
                            },
                        )

                        // Campo de texto: Apellido
                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth(),
                            value = lastName,
                            onValueChange = { lastName = it },
                            label = {
                                Text(text = stringResource(id = R.string.last_name))
                            }
                        )

                        // Botón para mostrar saludo o error
                        Button(
                            modifier = Modifier.fillMaxWidth(),
                            onClick = {
                                if (firstName.isNotBlank() && lastName.isNotBlank()) {
                                    fullName = "$firstName $lastName"
                                } else {
                                    fullName = ""
                                    val toast = Toast.makeText(
                                        context,
                                        enterNameErrorMessage,
                                        Toast.LENGTH_LONG
                                    )
                                    toast.setGravity(Gravity.CENTER, 0, 0)
                                    toast.show()
                                }
                            }
                        ) {
                            Text(text = "Enter")
                        }

                        // Mostrar saludo
                        if (fullName.isNotBlank()) {
                            Text(text = "$welcomeMessage $fullName!")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}
