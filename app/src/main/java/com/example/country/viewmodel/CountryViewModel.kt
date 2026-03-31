package com.example.country.viewmodel

import androidx.lifecycle.ViewModel
import com.example.country.R
import com.example.country.model.Country
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CountryViewModel : ViewModel() {
    private val _countries = MutableStateFlow<List<Country>>(emptyList())
    val countries: StateFlow<List<Country>> = _countries.asStateFlow()

    init {
        loadCountries()
    }

    private fun loadCountries() {
        _countries.value = listOf(
            Country(
                "France", "Paris", "FR", R.drawable.france,
                "La France est célèbre pour sa gastronomie, sa culture et la tour Eiffel."
            ),
            Country(
                "Canada", "Ottawa", "CA", R.drawable.canada,
                "Le deuxième plus grand pays du monde, connu pour ses paysages naturels et le hockey."
            ),
            Country(
                "Japon", "Tokyo", "JP", R.drawable.japon,
                "Archipel volcanique réputé pour sa technologie de pointe et ses traditions ancestrales."
            ),
            Country(
                "Belgique", "Bruxelles", "BE", R.drawable.belgique,
                "Pays connu pour son chocolat, ses gaufres et être le siège de l'Union Européenne."
            ),
            Country(
                "Suisse", "Berne", "CH", R.drawable.suise,
                "Célèbre pour ses Alpes, ses montres de luxe et son chocolat."
            ),
            Country(
                "Maroc", "Rabat", "MA", R.drawable.maroc,
                "Royaume d'Afrique du Nord connu pour ses médinas, son désert et son thé à la menthe."
            ),
            Country(
                "Sénégal", "Dakar", "SN", R.drawable.senegale,
                "Pays de la 'Teranga' (hospitalité), connu pour l'île de Gorée et sa musique."
            ),
            Country(
                "Brésil", "Brasília", "BR", R.drawable.bresil,
                "Le plus grand pays d'Amérique latine, célèbre pour son carnaval et le football."
            ),
            Country(
                "Allemagne", "Berlin", "DE", R.drawable.allmagne,
                "Puissance économique majeure connue pour son histoire, son ingénierie et l'Oktoberfest."
            ),
            Country(
                "Italie", "Rome", "IT", R.drawable.itali,
                "Berceau de l'Empire romain, réputé pour son art, sa mode et sa cuisine (pizza, pâtes)."
            )
        )
    }
}