package com.example.android_1sem

import java.time.LocalDate

class GamesRepository {
    val games = listOf(
        Game(1, "Minecraft", LocalDate.of(2011, 11, 18).toEpochDay()),
        Game(2, "GTA V", LocalDate.of(2013, 9, 17).toEpochDay()),
        Game(3, "The Witcher 3", LocalDate.of(2015, 5, 19).toEpochDay()),
        Game(4, "Mafia 2", LocalDate.of(2010, 8, 24).toEpochDay()),
        Game(5, "CS 2", LocalDate.of(2023, 9, 27).toEpochDay()),
        Game(6, "Valorant", LocalDate.of(2020, 6, 2).toEpochDay()),
        Game(7, "Batman: Arkham Knight", LocalDate.of(2015, 6, 23).toEpochDay()),
        Game(8, "Injustice: Gods Among Us", LocalDate.of(2013, 4, 16).toEpochDay()),
        Game(9, "God of War", LocalDate.of(2018, 4, 20).toEpochDay()),
        Game(10, "Terraria", LocalDate.of(2011, 5, 16).toEpochDay()),
        Game(11, "RDR 2", LocalDate.of(2018, 10, 26).toEpochDay()),
        Game(12, "Cuphead", LocalDate.of(2017, 9, 29).toEpochDay()),
        Game(13, "Toy Story 3", LocalDate.of(2010, 6, 15).toEpochDay()),
        Game(14, "R.E.P.O", LocalDate.of(2025, 2, 26).toEpochDay()),
        Game(15, "Resident Evil 4", LocalDate.of(2023, 3, 24).toEpochDay()),
        Game(16, "Geometry Dash", LocalDate.of(2013, 8, 13).toEpochDay()),
        Game(17, "Phasmophobia", LocalDate.of(2020, 9, 18).toEpochDay()),
        Game(18, "RV There Yet?", LocalDate.of(2025, 10, 21).toEpochDay()),
        Game(19, "Liar's Bar", LocalDate.of(2024, 10, 2).toEpochDay()),
        Game(20, "PAYDAY 2", LocalDate.of(2013, 8, 13).toEpochDay())
    )
}