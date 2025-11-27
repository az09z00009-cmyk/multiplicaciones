package orozco.omar.texst

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.AndroidFont
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import orozco.omar.texst.ui.theme.TexstTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            pantallaPrincipal();
        }
    }
}



@Preview(showBackground = true)
@Composable
fun pantallaPrincipal(modifier: Modifier = Modifier){

    //variable para la introducion de parametros
    var input by remember { mutableStateOf(TextFieldValue("")) }
    var resultado by remember { mutableStateOf("") }
    var bal1 by remember { mutableStateOf(Random.nextInt(1,10)) }
    var bal2 by remember { mutableStateOf(Random.nextInt(1,10)) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp),
        //espacio entre cada item
        verticalArrangement = Arrangement.spacedBy(40.dp)

    ){


        //espaciador para aplicacion movil por las notificaciones
        Spacer(modifier = Modifier.height(10.dp))

        Text("$bal1*$bal2",
            modifier = Modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 20.sp
              )

        Text("=",
            modifier = Modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 20.sp
        )

        //fila
        Row(   modifier = Modifier.fillMaxWidth(), //abarca el espacio nesesario
            // espacio entre campos
            //horizontalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.Center
        ){

            OutlinedTextField( // campo en donde se introdice el peso
                modifier = Modifier.fillMaxWidth(),
                value = input,
                onValueChange = { input = it },
                label = { Text( modifier = Modifier
                                .fillMaxWidth(),
                                textAlign = TextAlign.Center,
                                text = "ingrasa la respuesta")
                        },
            )
        }


        Button(
            onClick = { //si es clikeado
                //extracion de numero int
                //o declaracion nula
                val inp = input.text.toIntOrNull()
                //condicional para no resibir datos nulos
                if ( inp == bal1 * bal2 && inp != null) {
                    resultado = String.format("el resutado es correcto")


                } else {
                    resultado = "valor incorrecto"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ){
            if (resultado.isNotEmpty()) {// si el resultado no esta vacio muestra el resultado
                Text(text = resultado,
                    style = MaterialTheme.typography.bodyLarge,
                    )
            }else{
                Text("Comprobar $bal1*$bal2")
            }

        }

        Button({
            resultado = ""
            bal1 = Random.nextInt(1,10)
            bal2 = Random.nextInt(1,10)
        }){
            Text("resetear multiplicacion $bal1*$bal2")
        }

    }
}