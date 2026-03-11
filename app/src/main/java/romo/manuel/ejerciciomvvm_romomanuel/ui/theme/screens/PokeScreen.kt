package romo.manuel.ejerciciomvvm_romomanuel.ui.theme.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import romo.manuel.ejerciciomvvm_romomanuel.viewmodel.PokemonViewModel

@Composable
fun PokeScreen(

    // Si se usan varios viewModel, se especifica el tipo, por ejemplo, viewModelPokemon.
    viewModel: PokemonViewModel = viewModel()

){

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(text = "Atrapa el tuyo")
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                viewModel.buscarEnLaHierba()
            }
        ){
            Text(text = "Buscar en la hierba")
        }
        Spacer(modifier = Modifier.height(16.dp))

        viewModel.pokemonSalvaje?.let {
            Text(text = "Apareció ${it.name}")

            LazyColumn(){
                items(viewModel.capturados){ pokemon ->
                    Text(text = "${pokemon.name} - tipo: ${pokemon.type}")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    viewModel.capturar()
                }
            ){
                Text("Capturar")

            }
        }



        if(viewModel.seFue){
            Text("Se fué")
        } else{
            Text("")
        }




    }
}

@Preview (showBackground = true)
@Composable
fun PokeScreenPreview(){
    PokeScreen()
}