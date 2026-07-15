package com.example.superheores.data

import com.example.superheores.R
import com.example.superheores.model.Hero

/**
 * Fuente de datos estática de la app: expone la lista de héroes que se
 * mostrará en la [com.example.superheores.HeroesList].
 */
object HeroesRepository {

    val heroes: List<Hero> = listOf(
        Hero(R.string.hero_centella_name, R.string.hero_centella_description, R.drawable.hero_centella),
        Hero(R.string.hero_relampago_name, R.string.hero_relampago_description, R.drawable.hero_relampago),
        Hero(R.string.hero_escudo_name, R.string.hero_escudo_description, R.drawable.hero_escudo),
        Hero(R.string.hero_fenix_name, R.string.hero_fenix_description, R.drawable.hero_fenix),
        Hero(R.string.hero_prisma_name, R.string.hero_prisma_description, R.drawable.hero_prisma),
        Hero(R.string.hero_zafiro_name, R.string.hero_zafiro_description, R.drawable.hero_zafiro),
        Hero(R.string.hero_marea_name, R.string.hero_marea_description, R.drawable.hero_marea),
        Hero(R.string.hero_gaviota_name, R.string.hero_gaviota_description, R.drawable.hero_gaviota),
        Hero(R.string.hero_eclipse_name, R.string.hero_eclipse_description, R.drawable.hero_eclipse),
        Hero(R.string.hero_lobo_name, R.string.hero_lobo_description, R.drawable.hero_lobo),
        Hero(R.string.hero_aurora_name, R.string.hero_aurora_description, R.drawable.hero_aurora),
        Hero(R.string.hero_cometa_name, R.string.hero_cometa_description, R.drawable.hero_cometa),
    )
}
