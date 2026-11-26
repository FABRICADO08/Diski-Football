package com.example.data.seed

import com.example.data.model.PlayerEntity
import com.example.data.model.PlayerPosition
import com.example.data.model.TeamEntity

object SouthAfricanPlayersData {

    fun generateAllPlayers(teams: List<TeamEntity>): List<PlayerEntity> {
        val playerList = mutableListOf<PlayerEntity>()

        for (team in teams) {
            when (team.id) {
                "mamelodi_sundowns" -> playerList.addAll(generateSundownsSquad(team.id))
                "orlando_pirates" -> playerList.addAll(generatePiratesSquad(team.id))
                "kaizer_chiefs" -> playerList.addAll(generateChiefsSquad(team.id))
                "stellenbosch_fc" -> playerList.addAll(generateStellenboschSquad(team.id))
                "supersport_united" -> playerList.addAll(generateSuperSportSquad(team.id))
                "amazulu_fc" -> playerList.addAll(generateAmaZuluSquad(team.id))
                "sekhukhune_united" -> playerList.addAll(generateSekhukhuneSquad(team.id))
                "ts_galaxy" -> playerList.addAll(generateTSGalaxySquad(team.id))
                "cape_town_city" -> playerList.addAll(generateCTCitySquad(team.id))
                "magesi_fc" -> playerList.addAll(generateMagesiSquad(team.id))
                "polokwane_city" -> playerList.addAll(generatePolokwaneCitySquad(team.id))
                "chippa_united" -> playerList.addAll(generateChippaSquad(team.id))
                "golden_arrows" -> playerList.addAll(generateGoldenArrowsSquad(team.id))
                "richards_bay_fc" -> playerList.addAll(generateRichardsBaySquad(team.id))
                "royal_am" -> playerList.addAll(generateRoyalAMSquad(team.id))
                "marumo_gallants" -> playerList.addAll(generateMarumoGallantsSquad(team.id))
                "cape_town_spurs" -> playerList.addAll(generateCTSpursSquad(team.id))
                "baroka_fc" -> playerList.addAll(generateBarokaSquad(team.id))
                "black_leopards" -> playerList.addAll(generateBlackLeopardsSquad(team.id))
                "university_of_pretoria" -> playerList.addAll(generateAmatuksSquad(team.id))
                "durban_city_fc" -> playerList.addAll(generateDurbanCitySquad(team.id))
                "jdr_stars" -> playerList.addAll(generateJDRStarsSquad(team.id))
                "casric_stars" -> playerList.addAll(generateCasricStarsSquad(team.id))
                "hungry_lions" -> playerList.addAll(generateHungryLionsSquad(team.id))
                "upington_city" -> playerList.addAll(generateUpingtonCitySquad(team.id))
                "orbit_college" -> playerList.addAll(generateOrbitCollegeSquad(team.id))
                "venda_fc" -> playerList.addAll(generateVendaFCSquad(team.id))
                "pretoria_callies" -> playerList.addAll(generatePretoriaCalliesSquad(team.id))
                "milford_fc" -> playerList.addAll(generateMilfordSquad(team.id))
                "highbury_fc" -> playerList.addAll(generateHighburySquad(team.id))
                "kruger_united" -> playerList.addAll(generateKrugerUnitedSquad(team.id))
                "leruma_united" -> playerList.addAll(generateLerumaUnitedSquad(team.id))
                else -> playerList.addAll(generateGenericSquad(team))
            }
        }

        return playerList
    }

    private fun generateSundownsSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Ronwen Williams", position = PlayerPosition.GK,
            jerseyNumber = 30, age = 34, overall = 86, pace = 65, shooting = 30, passing = 80,
            dribbling = 62, defending = 86, physical = 76, stamina = 86, marketValue = 32_000_000L,
            weeklyWage = 140_000L, contractYearsRemaining = 3, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Khuliso Mudau", position = PlayerPosition.RB,
            jerseyNumber = 25, age = 31, overall = 83, pace = 86, shooting = 64, passing = 77,
            dribbling = 81, defending = 82, physical = 83, stamina = 88, marketValue = 24_000_000L,
            weeklyWage = 105_000L, contractYearsRemaining = 2, isCaptain = false, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Grant Kekana", position = PlayerPosition.CB,
            jerseyNumber = 20, age = 33, overall = 80, pace = 70, shooting = 45, passing = 73,
            dribbling = 67, defending = 82, physical = 83, stamina = 80, marketValue = 14_000_000L,
            weeklyWage = 90_000L, contractYearsRemaining = 2, isCaptain = false, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Mothobi Mvala", position = PlayerPosition.CB,
            jerseyNumber = 34, age = 32, overall = 80, pace = 69, shooting = 50, passing = 71,
            dribbling = 65, defending = 83, physical = 86, stamina = 82, marketValue = 13_000_000L,
            weeklyWage = 85_000L, contractYearsRemaining = 2, isCaptain = false, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Aubrey Modiba", position = PlayerPosition.LB,
            jerseyNumber = 17, age = 31, overall = 82, pace = 82, shooting = 75, passing = 83,
            dribbling = 80, defending = 78, physical = 76, stamina = 85, marketValue = 20_000_000L,
            weeklyWage = 95_000L, contractYearsRemaining = 2, isCaptain = false, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Teboho Mokoena", position = PlayerPosition.CDM,
            jerseyNumber = 4, age = 29, overall = 86, pace = 79, shooting = 86, passing = 87,
            dribbling = 82, defending = 84, physical = 85, stamina = 92, marketValue = 42_000_000L,
            weeklyWage = 145_000L, contractYearsRemaining = 3, isCaptain = false, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Marcelo Allende", position = PlayerPosition.CM,
            jerseyNumber = 11, age = 27, nationality = "Chile", overall = 85, pace = 80, shooting = 78, passing = 88,
            dribbling = 86, defending = 73, physical = 75, stamina = 88, marketValue = 35_000_000L,
            weeklyWage = 125_000L, contractYearsRemaining = 3, isCaptain = false, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Lucas Ribeiro Costa", position = PlayerPosition.RW,
            jerseyNumber = 10, age = 28, nationality = "Brazil", overall = 86, pace = 87, shooting = 85, passing = 84,
            dribbling = 89, defending = 58, physical = 77, stamina = 86, marketValue = 44_000_000L,
            weeklyWage = 140_000L, contractYearsRemaining = 3, isCaptain = false, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Themba Zwane", position = PlayerPosition.CAM,
            jerseyNumber = 18, age = 37, overall = 80, pace = 72, shooting = 79, passing = 87,
            dribbling = 86, defending = 54, physical = 68, stamina = 74, marketValue = 10_000_000L,
            weeklyWage = 135_000L, contractYearsRemaining = 1, isCaptain = false, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Iqraam Rayners", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 30, overall = 84, pace = 89, shooting = 85, passing = 77,
            dribbling = 83, defending = 55, physical = 80, stamina = 87, marketValue = 30_000_000L,
            weeklyWage = 110_000L, contractYearsRemaining = 3, isCaptain = false, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Tashreeq Matthews", position = PlayerPosition.LW,
            jerseyNumber = 12, age = 26, overall = 82, pace = 88, shooting = 80, passing = 79,
            dribbling = 84, defending = 53, physical = 73, stamina = 85, marketValue = 24_000_000L,
            weeklyWage = 85_000L, contractYearsRemaining = 3, isCaptain = false, isStartingEleven = true
        ),
        // Bench
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Denis Onyango", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 41, nationality = "Uganda", overall = 76, pace = 48, shooting = 25, passing = 65,
            dribbling = 48, defending = 77, physical = 79, stamina = 68, marketValue = 3_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Kegan Johannes", position = PlayerPosition.CB,
            jerseyNumber = 2, age = 25, overall = 79, pace = 77, shooting = 52, passing = 74,
            dribbling = 71, defending = 80, physical = 81, stamina = 84, marketValue = 16_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 3, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Sphelele Mkhulise", position = PlayerPosition.CM,
            jerseyNumber = 21, age = 30, overall = 78, pace = 76, shooting = 72, passing = 78,
            dribbling = 79, defending = 71, physical = 73, stamina = 82, marketValue = 11_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Peter Shalulile", position = PlayerPosition.ST,
            jerseyNumber = 38, age = 33, nationality = "Namibia", overall = 83, pace = 86, shooting = 85, passing = 73,
            dribbling = 79, defending = 54, physical = 83, stamina = 86, marketValue = 22_000_000L,
            weeklyWage = 130_000L, contractYearsRemaining = 2, isStartingEleven = false
        )
    )

    private fun generatePiratesSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Sipho Chaine", position = PlayerPosition.GK,
            jerseyNumber = 24, age = 29, overall = 82, pace = 63, shooting = 28, passing = 78,
            dribbling = 59, defending = 82, physical = 78, stamina = 85, marketValue = 20_000_000L,
            weeklyWage = 85_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Thabiso Monyane", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 26, overall = 79, pace = 85, shooting = 62, passing = 75,
            dribbling = 77, defending = 78, physical = 78, stamina = 86, marketValue = 16_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Olisa Ndah", position = PlayerPosition.CB,
            jerseyNumber = 49, age = 28, nationality = "Nigeria", overall = 83, pace = 77, shooting = 49, passing = 76,
            dribbling = 73, defending = 84, physical = 86, stamina = 85, marketValue = 28_000_000L,
            weeklyWage = 105_000L, contractYearsRemaining = 3, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Tapelo Xoki", position = PlayerPosition.CB,
            jerseyNumber = 27, age = 31, overall = 81, pace = 70, shooting = 69, passing = 74,
            dribbling = 66, defending = 82, physical = 84, stamina = 82, marketValue = 17_000_000L,
            weeklyWage = 85_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Deon Hotto", position = PlayerPosition.LB,
            jerseyNumber = 7, age = 35, nationality = "Namibia", overall = 79, pace = 81, shooting = 74, passing = 80,
            dribbling = 77, defending = 76, physical = 77, stamina = 86, marketValue = 9_000_000L,
            weeklyWage = 85_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Makhehlene Makhaula", position = PlayerPosition.CDM,
            jerseyNumber = 16, age = 36, overall = 78, pace = 66, shooting = 59, passing = 76,
            dribbling = 71, defending = 82, physical = 84, stamina = 80, marketValue = 6_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Thalente Mbatha", position = PlayerPosition.CM,
            jerseyNumber = 28, age = 26, overall = 83, pace = 81, shooting = 80, passing = 84,
            dribbling = 83, defending = 80, physical = 82, stamina = 90, marketValue = 28_000_000L,
            weeklyWage = 95_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Patrick Maswanganyi", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 28, overall = 85, pace = 85, shooting = 83, passing = 87,
            dribbling = 89, defending = 63, physical = 75, stamina = 87, marketValue = 38_000_000L,
            weeklyWage = 125_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Monnapule Saleng", position = PlayerPosition.RW,
            jerseyNumber = 14, age = 28, overall = 83, pace = 89, shooting = 83, passing = 79,
            dribbling = 86, defending = 58, physical = 76, stamina = 86, marketValue = 30_000_000L,
            weeklyWage = 110_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Tshegofatso Mabasa", position = PlayerPosition.ST,
            jerseyNumber = 19, age = 30, overall = 83, pace = 81, shooting = 86, passing = 73,
            dribbling = 78, defending = 50, physical = 85, stamina = 84, marketValue = 25_000_000L,
            weeklyWage = 100_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Relebohile Mofokeng", position = PlayerPosition.LW,
            jerseyNumber = 38, age = 21, overall = 86, pace = 93, shooting = 82, passing = 85,
            dribbling = 92, defending = 55, physical = 72, stamina = 88, marketValue = 48_000_000L,
            weeklyWage = 110_000L, contractYearsRemaining = 4, isStartingEleven = true
        ),
        // Bench
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Melusi Buthelezi", position = PlayerPosition.GK,
            jerseyNumber = 35, age = 28, overall = 77, pace = 61, shooting = 25, passing = 69,
            dribbling = 55, defending = 77, physical = 77, stamina = 81, marketValue = 9_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Mohau Nkota", position = PlayerPosition.RW,
            jerseyNumber = 34, age = 21, overall = 79, pace = 91, shooting = 76, passing = 76,
            dribbling = 85, defending = 52, physical = 72, stamina = 86, marketValue = 18_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 4, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Kabelo Dlamini", position = PlayerPosition.CAM,
            jerseyNumber = 18, age = 30, overall = 80, pace = 79, shooting = 81, passing = 82,
            dribbling = 82, defending = 56, physical = 72, stamina = 82, marketValue = 15_000_000L,
            weeklyWage = 75_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Evidence Makgopa", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 26, overall = 81, pace = 83, shooting = 81, passing = 71,
            dribbling = 75, defending = 55, physical = 86, stamina = 85, marketValue = 20_000_000L,
            weeklyWage = 80_000L, contractYearsRemaining = 3, isStartingEleven = false
        )
    )

    private fun generateChiefsSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Fiacre Ntwari", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 27, nationality = "Rwanda", overall = 81, pace = 63, shooting = 26, passing = 72,
            dribbling = 56, defending = 82, physical = 78, stamina = 84, marketValue = 16_000_000L,
            weeklyWage = 80_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Reeve Frosler", position = PlayerPosition.RB,
            jerseyNumber = 39, age = 28, overall = 79, pace = 83, shooting = 65, passing = 77,
            dribbling = 77, defending = 78, physical = 77, stamina = 86, marketValue = 15_000_000L,
            weeklyWage = 80_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Inacio Miguel", position = PlayerPosition.CB,
            jerseyNumber = 84, age = 30, nationality = "Angola", overall = 82, pace = 75, shooting = 52, passing = 76,
            dribbling = 72, defending = 83, physical = 85, stamina = 86, marketValue = 22_000_000L,
            weeklyWage = 95_000L, contractYearsRemaining = 3, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Rushwin Dortley", position = PlayerPosition.CB,
            jerseyNumber = 14, age = 24, overall = 81, pace = 78, shooting = 52, passing = 76,
            dribbling = 72, defending = 82, physical = 83, stamina = 86, marketValue = 22_000_000L,
            weeklyWage = 75_000L, contractYearsRemaining = 4, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Bradley Cross", position = PlayerPosition.LB,
            jerseyNumber = 48, age = 25, overall = 79, pace = 82, shooting = 60, passing = 76,
            dribbling = 76, defending = 78, physical = 78, stamina = 86, marketValue = 15_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Edson Castillo", position = PlayerPosition.CDM,
            jerseyNumber = 17, age = 32, nationality = "Venezuela", overall = 79, pace = 72, shooting = 74, passing = 79,
            dribbling = 76, defending = 80, physical = 82, stamina = 84, marketValue = 13_000_000L,
            weeklyWage = 85_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Yusuf Maart", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 31, overall = 79, pace = 75, shooting = 77, passing = 81,
            dribbling = 78, defending = 75, physical = 78, stamina = 85, marketValue = 14_000_000L,
            weeklyWage = 80_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Mduduzi Shabalala", position = PlayerPosition.CAM,
            jerseyNumber = 42, age = 22, overall = 83, pace = 87, shooting = 81, passing = 83,
            dribbling = 86, defending = 56, physical = 70, stamina = 86, marketValue = 26_000_000L,
            weeklyWage = 85_000L, contractYearsRemaining = 4, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Mfundo Vilakazi", position = PlayerPosition.RW,
            jerseyNumber = 28, age = 21, overall = 81, pace = 90, shooting = 78, passing = 81,
            dribbling = 92, defending = 52, physical = 68, stamina = 86, marketValue = 22_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 4, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Wandile Duba", position = PlayerPosition.ST,
            jerseyNumber = 36, age = 22, overall = 80, pace = 88, shooting = 81, passing = 72,
            dribbling = 80, defending = 49, physical = 76, stamina = 85, marketValue = 18_000_000L,
            weeklyWage = 65_000L, contractYearsRemaining = 4, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Gaston Sirino", position = PlayerPosition.LW,
            jerseyNumber = 10, age = 35, nationality = "Uruguay", overall = 79, pace = 79, shooting = 80, passing = 83,
            dribbling = 83, defending = 52, physical = 68, stamina = 78, marketValue = 10_000_000L,
            weeklyWage = 100_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        // Bench
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Brandon Petersen", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 32, overall = 76, pace = 57, shooting = 25, passing = 68,
            dribbling = 52, defending = 76, physical = 76, stamina = 80, marketValue = 6_500_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Given Msimango", position = PlayerPosition.CB,
            jerseyNumber = 25, age = 29, overall = 78, pace = 72, shooting = 48, passing = 73,
            dribbling = 68, defending = 79, physical = 80, stamina = 82, marketValue = 12_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Samkelo Zwane", position = PlayerPosition.CM,
            jerseyNumber = 22, age = 24, overall = 78, pace = 76, shooting = 72, passing = 82,
            dribbling = 79, defending = 74, physical = 76, stamina = 84, marketValue = 14_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 3, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Ashley Du Preez", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 29, overall = 79, pace = 90, shooting = 77, passing = 73,
            dribbling = 80, defending = 52, physical = 76, stamina = 84, marketValue = 15_000_000L,
            weeklyWage = 75_000L, contractYearsRemaining = 2, isStartingEleven = false
        )
    )

    private fun generateStellenboschSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Sage Stephens", position = PlayerPosition.GK,
            jerseyNumber = 17, age = 35, overall = 80, pace = 60, shooting = 26, passing = 73,
            dribbling = 55, defending = 81, physical = 78, stamina = 82, marketValue = 12_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 2, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Kyle Jurgens", position = PlayerPosition.RB,
            jerseyNumber = 26, age = 23, overall = 78, pace = 83, shooting = 59, passing = 75,
            dribbling = 75, defending = 78, physical = 77, stamina = 86, marketValue = 13_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Ismael Toure", position = PlayerPosition.CB,
            jerseyNumber = 45, age = 28, nationality = "Ivory Coast", overall = 81, pace = 76, shooting = 50, passing = 72,
            dribbling = 68, defending = 82, physical = 86, stamina = 84, marketValue = 20_000_000L,
            weeklyWage = 75_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Athenkosi Mcaba", position = PlayerPosition.CB,
            jerseyNumber = 27, age = 24, overall = 81, pace = 75, shooting = 48, passing = 75,
            dribbling = 71, defending = 82, physical = 80, stamina = 85, marketValue = 20_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Fawaaz Basadien", position = PlayerPosition.LB,
            jerseyNumber = 21, age = 29, overall = 82, pace = 84, shooting = 75, passing = 83,
            dribbling = 80, defending = 79, physical = 78, stamina = 88, marketValue = 24_000_000L,
            weeklyWage = 80_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Sihle Nduli", position = PlayerPosition.CDM,
            jerseyNumber = 8, age = 30, overall = 78, pace = 74, shooting = 64, passing = 77,
            dribbling = 75, defending = 80, physical = 82, stamina = 85, marketValue = 12_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Jayden Adams", position = PlayerPosition.CM,
            jerseyNumber = 23, age = 25, overall = 83, pace = 82, shooting = 79, passing = 85,
            dribbling = 84, defending = 78, physical = 81, stamina = 90, marketValue = 30_000_000L,
            weeklyWage = 90_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Andre de Jong", position = PlayerPosition.CAM,
            jerseyNumber = 18, age = 29, nationality = "New Zealand", overall = 80, pace = 78, shooting = 80, passing = 81,
            dribbling = 80, defending = 60, physical = 78, stamina = 84, marketValue = 15_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Devin Titus", position = PlayerPosition.RW,
            jerseyNumber = 34, age = 25, overall = 82, pace = 90, shooting = 80, passing = 76,
            dribbling = 84, defending = 58, physical = 77, stamina = 90, marketValue = 24_000_000L,
            weeklyWage = 80_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Lehlohonolo Mojela", position = PlayerPosition.ST,
            jerseyNumber = 11, age = 30, overall = 80, pace = 86, shooting = 82, passing = 72,
            dribbling = 79, defending = 50, physical = 81, stamina = 85, marketValue = 16_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Chumani Butsaka", position = PlayerPosition.LW,
            jerseyNumber = 7, age = 25, overall = 80, pace = 87, shooting = 77, passing = 78,
            dribbling = 82, defending = 53, physical = 73, stamina = 85, marketValue = 17_000_000L,
            weeklyWage = 65_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        // Bench
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Oscarine Masuluke", position = PlayerPosition.GK,
            jerseyNumber = 30, age = 33, overall = 75, pace = 54, shooting = 35, passing = 65,
            dribbling = 50, defending = 75, physical = 78, stamina = 77, marketValue = 5_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Omega Mdaka", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 22, overall = 76, pace = 83, shooting = 56, passing = 72,
            dribbling = 74, defending = 75, physical = 73, stamina = 82, marketValue = 8_000_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 3, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Genino Palace", position = PlayerPosition.CM,
            jerseyNumber = 6, age = 27, overall = 77, pace = 76, shooting = 72, passing = 78,
            dribbling = 77, defending = 74, physical = 76, stamina = 82, marketValue = 10_000_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Ashley Cupido", position = PlayerPosition.ST,
            jerseyNumber = 10, age = 25, overall = 79, pace = 86, shooting = 80, passing = 70,
            dribbling = 78, defending = 49, physical = 79, stamina = 84, marketValue = 15_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 3, isStartingEleven = false
        )
    )

    private fun generateSuperSportSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Ricardo Goss", position = PlayerPosition.GK,
            jerseyNumber = 20, age = 32, overall = 80, pace = 62, shooting = 26, passing = 73,
            dribbling = 55, defending = 81, physical = 77, stamina = 82, marketValue = 14_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Nyiko Mobbie", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 32, overall = 78, pace = 81, shooting = 58, passing = 74,
            dribbling = 73, defending = 78, physical = 78, stamina = 84, marketValue = 10_000_000L,
            weeklyWage = 65_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Thulani Hlatshwayo", position = PlayerPosition.CB,
            jerseyNumber = 3, age = 36, overall = 78, pace = 65, shooting = 52, passing = 70,
            dribbling = 63, defending = 80, physical = 83, stamina = 78, marketValue = 6_000_000L,
            weeklyWage = 75_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Neo Rapoo", position = PlayerPosition.CB,
            jerseyNumber = 25, age = 23, overall = 78, pace = 77, shooting = 46, passing = 73,
            dribbling = 69, defending = 78, physical = 78, stamina = 84, marketValue = 12_000_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Lyle Lakay", position = PlayerPosition.LB,
            jerseyNumber = 14, age = 35, overall = 78, pace = 78, shooting = 77, passing = 83,
            dribbling = 76, defending = 74, physical = 75, stamina = 80, marketValue = 7_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Grant Margeman", position = PlayerPosition.CM,
            jerseyNumber = 23, age = 28, overall = 80, pace = 77, shooting = 76, passing = 82,
            dribbling = 81, defending = 76, physical = 77, stamina = 86, marketValue = 17_000_000L,
            weeklyWage = 75_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Siphesihle Ndlovu", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 29, overall = 79, pace = 78, shooting = 73, passing = 79,
            dribbling = 79, defending = 77, physical = 78, stamina = 87, marketValue = 14_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Vincent Pule", position = PlayerPosition.RW,
            jerseyNumber = 11, age = 34, overall = 78, pace = 80, shooting = 78, passing = 79,
            dribbling = 80, defending = 55, physical = 73, stamina = 78, marketValue = 8_000_000L,
            weeklyWage = 75_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Gape Moralo", position = PlayerPosition.CAM,
            jerseyNumber = 28, age = 26, overall = 77, pace = 78, shooting = 74, passing = 79,
            dribbling = 78, defending = 62, physical = 73, stamina = 83, marketValue = 10_000_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Terrence Dzvukamanja", position = PlayerPosition.ST,
            jerseyNumber = 10, age = 32, nationality = "Zimbabwe", overall = 79, pace = 81, shooting = 80, passing = 74,
            dribbling = 78, defending = 54, physical = 80, stamina = 82, marketValue = 12_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Bradley Grobler", position = PlayerPosition.ST,
            jerseyNumber = 7, age = 38, overall = 77, pace = 71, shooting = 83, passing = 71,
            dribbling = 73, defending = 47, physical = 80, stamina = 74, marketValue = 5_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        // Bench
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Washington Arubi", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 40, nationality = "Zimbabwe", overall = 73, pace = 50, shooting = 24, passing = 65,
            dribbling = 48, defending = 74, physical = 75, stamina = 72, marketValue = 2_500_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Pogiso Sanoka", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 34, overall = 75, pace = 70, shooting = 48, passing = 69,
            dribbling = 65, defending = 76, physical = 79, stamina = 76, marketValue = 5_000_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Keanin Ayer", position = PlayerPosition.CM,
            jerseyNumber = 16, age = 26, nationality = "Ghana", overall = 76, pace = 76, shooting = 71, passing = 77,
            dribbling = 76, defending = 72, physical = 75, stamina = 81, marketValue = 8_000_000L,
            weeklyWage = 48_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Donay Jansen", position = PlayerPosition.LW,
            jerseyNumber = 35, age = 23, overall = 78, pace = 87, shooting = 76, passing = 74,
            dribbling = 80, defending = 51, physical = 72, stamina = 83, marketValue = 12_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 3, isStartingEleven = false
        )
    )

    private fun generateAmaZuluSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Veli Mothwa", position = PlayerPosition.GK,
            jerseyNumber = 44, age = 35, overall = 78, pace = 61, shooting = 26, passing = 70,
            dribbling = 56, defending = 79, physical = 78, stamina = 81, marketValue = 8_500_000L,
            weeklyWage = 65_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Wayde Jooste", position = PlayerPosition.RB,
            jerseyNumber = 26, age = 35, overall = 75, pace = 78, shooting = 62, passing = 72,
            dribbling = 73, defending = 74, physical = 74, stamina = 80, marketValue = 5_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Taariq Fielies", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 34, overall = 76, pace = 68, shooting = 50, passing = 71,
            dribbling = 65, defending = 77, physical = 81, stamina = 78, marketValue = 6_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Abbubaker Mobara", position = PlayerPosition.CB,
            jerseyNumber = 2, age = 32, overall = 76, pace = 72, shooting = 54, passing = 72,
            dribbling = 69, defending = 77, physical = 78, stamina = 80, marketValue = 7_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Riaan Hanamub", position = PlayerPosition.LB,
            jerseyNumber = 14, age = 31, nationality = "Namibia", overall = 78, pace = 82, shooting = 64, passing = 78,
            dribbling = 76, defending = 77, physical = 78, stamina = 85, marketValue = 10_000_000L,
            weeklyWage = 65_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Ethan Brooks", position = PlayerPosition.CM,
            jerseyNumber = 18, age = 25, overall = 78, pace = 79, shooting = 73, passing = 79,
            dribbling = 79, defending = 75, physical = 77, stamina = 86, marketValue = 14_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Ben Motshwari", position = PlayerPosition.CDM,
            jerseyNumber = 22, age = 35, overall = 76, pace = 70, shooting = 62, passing = 75,
            dribbling = 73, defending = 78, physical = 79, stamina = 80, marketValue = 5_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Hendrick Ekstein", position = PlayerPosition.CAM,
            jerseyNumber = 27, age = 35, overall = 76, pace = 75, shooting = 74, passing = 79,
            dribbling = 81, defending = 53, physical = 68, stamina = 76, marketValue = 5_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Augustine Mulenga", position = PlayerPosition.RW,
            jerseyNumber = 17, age = 36, nationality = "Zambia", overall = 76, pace = 79, shooting = 76, passing = 76,
            dribbling = 79, defending = 49, physical = 73, stamina = 76, marketValue = 5_500_000L,
            weeklyWage = 65_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Junior Dion", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 30, nationality = "Ivory Coast", overall = 77, pace = 79, shooting = 79, passing = 68,
            dribbling = 74, defending = 48, physical = 82, stamina = 81, marketValue = 9_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Tshepang Moremi", position = PlayerPosition.LW,
            jerseyNumber = 19, age = 26, overall = 77, pace = 86, shooting = 75, passing = 75,
            dribbling = 80, defending = 52, physical = 73, stamina = 83, marketValue = 11_000_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        // Bench
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Richard Ofori", position = PlayerPosition.GK,
            jerseyNumber = 31, age = 32, nationality = "Ghana", overall = 76, pace = 57, shooting = 24, passing = 68,
            dribbling = 54, defending = 76, physical = 78, stamina = 79, marketValue = 6_500_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Thembela Sikhakhane", position = PlayerPosition.CB,
            jerseyNumber = 24, age = 33, overall = 74, pace = 71, shooting = 47, passing = 69,
            dribbling = 65, defending = 75, physical = 77, stamina = 76, marketValue = 4_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Rally Bwalya", position = PlayerPosition.CM,
            jerseyNumber = 10, age = 31, nationality = "Zambia", overall = 75, pace = 75, shooting = 72, passing = 77,
            dribbling = 76, defending = 62, physical = 72, stamina = 79, marketValue = 5_500_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Bongi Ntuli", position = PlayerPosition.ST,
            jerseyNumber = 7, age = 28, overall = 75, pace = 80, shooting = 76, passing = 67,
            dribbling = 74, defending = 48, physical = 80, stamina = 79, marketValue = 6_500_000L,
            weeklyWage = 48_000L, contractYearsRemaining = 2, isStartingEleven = false
        )
    )

    private fun generateSekhukhuneSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Badra Ali Sangare", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 40, nationality = "Ivory Coast", overall = 76, pace = 56, shooting = 25, passing = 70,
            dribbling = 52, defending = 78, physical = 76, stamina = 74, marketValue = 4_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Njabulo Ngcobo", position = PlayerPosition.CB,
            jerseyNumber = 27, age = 32, overall = 78, pace = 72, shooting = 48, passing = 73,
            dribbling = 68, defending = 79, physical = 81, stamina = 82, marketValue = 10_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Daniel Cardoso", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 37, overall = 76, pace = 63, shooting = 60, passing = 72,
            dribbling = 63, defending = 78, physical = 80, stamina = 75, marketValue = 3_500_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Vuyo Letlapa", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 27, overall = 77, pace = 82, shooting = 56, passing = 73,
            dribbling = 74, defending = 77, physical = 76, stamina = 85, marketValue = 9_500_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Sikhosana Katlego", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 28, overall = 77, pace = 82, shooting = 58, passing = 74,
            dribbling = 74, defending = 77, physical = 77, stamina = 85, marketValue = 9_000_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Linda Mntambo", position = PlayerPosition.CM,
            jerseyNumber = 23, age = 37, overall = 76, pace = 71, shooting = 76, passing = 80,
            dribbling = 78, defending = 73, physical = 76, stamina = 76, marketValue = 4_500_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Jamie Webber", position = PlayerPosition.CM,
            jerseyNumber = 12, age = 28, overall = 79, pace = 78, shooting = 79, passing = 81,
            dribbling = 80, defending = 73, physical = 77, stamina = 87, marketValue = 15_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Sipho Mbule", position = PlayerPosition.CAM,
            jerseyNumber = 21, age = 28, overall = 81, pace = 80, shooting = 81, passing = 84,
            dribbling = 85, defending = 66, physical = 78, stamina = 84, marketValue = 24_000_000L,
            weeklyWage = 95_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Shaune Mogaila", position = PlayerPosition.RW,
            jerseyNumber = 14, age = 31, overall = 77, pace = 87, shooting = 74, passing = 74,
            dribbling = 81, defending = 56, physical = 74, stamina = 84, marketValue = 9_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Chibuike Ohizu", position = PlayerPosition.ST,
            jerseyNumber = 34, age = 30, nationality = "Nigeria", overall = 78, pace = 81, shooting = 80, passing = 69,
            dribbling = 75, defending = 50, physical = 84, stamina = 82, marketValue = 11_000_000L,
            weeklyWage = 65_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Andy Boyeli", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 25, nationality = "DR Congo", overall = 79, pace = 86, shooting = 81, passing = 70,
            dribbling = 79, defending = 48, physical = 82, stamina = 86, marketValue = 16_000_000L,
            weeklyWage = 65_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        // Bench
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Loydt Kazapua", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 37, nationality = "Namibia", overall = 73, pace = 52, shooting = 25, passing = 65,
            dribbling = 48, defending = 74, physical = 75, stamina = 74, marketValue = 2_500_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Tresor Yamba", position = PlayerPosition.CB,
            jerseyNumber = 15, age = 24, nationality = "DR Congo", overall = 76, pace = 75, shooting = 46, passing = 70,
            dribbling = 66, defending = 77, physical = 83, stamina = 82, marketValue = 9_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 3, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Kamohelo Mokotjo", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 35, overall = 75, pace = 67, shooting = 65, passing = 78,
            dribbling = 74, defending = 76, physical = 75, stamina = 76, marketValue = 3_500_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Tshepo Mokoena", position = PlayerPosition.LW,
            jerseyNumber = 17, age = 26, overall = 76, pace = 85, shooting = 73, passing = 73,
            dribbling = 77, defending = 52, physical = 71, stamina = 82, marketValue = 8_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 2, isStartingEleven = false
        )
    )

    private fun generateTSGalaxySquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Ira Tape", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 29, nationality = "Ivory Coast", overall = 77, pace = 60, shooting = 25, passing = 69,
            dribbling = 54, defending = 78, physical = 77, stamina = 82, marketValue = 9_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Marks Munyai", position = PlayerPosition.RB,
            jerseyNumber = 23, age = 34, overall = 75, pace = 76, shooting = 57, passing = 71,
            dribbling = 71, defending = 75, physical = 75, stamina = 79, marketValue = 4_500_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "McBeth Mahlangu", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 25, overall = 79, pace = 76, shooting = 47, passing = 72,
            dribbling = 69, defending = 80, physical = 83, stamina = 86, marketValue = 14_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Samukelo Kabini", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 22, overall = 78, pace = 85, shooting = 62, passing = 75,
            dribbling = 78, defending = 77, physical = 76, stamina = 88, marketValue = 13_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Khulumani Ndamane", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 26, overall = 76, pace = 74, shooting = 45, passing = 70,
            dribbling = 67, defending = 77, physical = 81, stamina = 83, marketValue = 8_500_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Mpho Mvelase", position = PlayerPosition.CDM,
            jerseyNumber = 12, age = 33, overall = 75, pace = 71, shooting = 64, passing = 75,
            dribbling = 74, defending = 76, physical = 78, stamina = 80, marketValue = 5_000_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Sphiwe Mahlangu", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 29, overall = 76, pace = 77, shooting = 74, passing = 77,
            dribbling = 78, defending = 70, physical = 74, stamina = 84, marketValue = 8_500_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Puso Dithejane", position = PlayerPosition.RW,
            jerseyNumber = 17, age = 22, overall = 80, pace = 89, shooting = 77, passing = 77,
            dribbling = 84, defending = 59, physical = 74, stamina = 87, marketValue = 18_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 4, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Thato Khiba", position = PlayerPosition.CAM,
            jerseyNumber = 20, age = 29, overall = 77, pace = 78, shooting = 74, passing = 78,
            dribbling = 78, defending = 68, physical = 75, stamina = 84, marketValue = 9_500_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Samir Nurkovic", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 34, nationality = "Serbia", overall = 77, pace = 71, shooting = 82, passing = 70,
            dribbling = 73, defending = 49, physical = 85, stamina = 74, marketValue = 7_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Dzenan Zajmovic", position = PlayerPosition.ST,
            jerseyNumber = 27, age = 31, nationality = "Bosnia", overall = 77, pace = 78, shooting = 79, passing = 70,
            dribbling = 76, defending = 48, physical = 82, stamina = 80, marketValue = 9_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        // Bench
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Wensten van der Linde", position = PlayerPosition.GK,
            jerseyNumber = 32, age = 32, overall = 73, pace = 55, shooting = 22, passing = 64,
            dribbling = 50, defending = 74, physical = 74, stamina = 77, marketValue = 3_000_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Vuyo Mere", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 42, overall = 71, pace = 60, shooting = 48, passing = 71,
            dribbling = 66, defending = 73, physical = 70, stamina = 66, marketValue = 1_000_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Lindokuhle Mbatha", position = PlayerPosition.RW,
            jerseyNumber = 35, age = 40, overall = 73, pace = 74, shooting = 71, passing = 73,
            dribbling = 76, defending = 52, physical = 68, stamina = 70, marketValue = 1_500_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Victor Letsoalo", position = PlayerPosition.ST,
            jerseyNumber = 11, age = 33, overall = 75, pace = 79, shooting = 76, passing = 68,
            dribbling = 73, defending = 48, physical = 77, stamina = 79, marketValue = 5_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 1, isStartingEleven = false
        )
    )

    private fun generateCTCitySquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Darren Keet", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 37, overall = 77, pace = 58, shooting = 26, passing = 73,
            dribbling = 53, defending = 78, physical = 77, stamina = 78, marketValue = 5_000_000L,
            weeklyWage = 65_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Keanu Cupido", position = PlayerPosition.CB,
            jerseyNumber = 15, age = 28, overall = 78, pace = 75, shooting = 48, passing = 73,
            dribbling = 69, defending = 79, physical = 81, stamina = 84, marketValue = 11_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Lorenzo Gordinho", position = PlayerPosition.CB,
            jerseyNumber = 25, age = 32, overall = 75, pace = 68, shooting = 52, passing = 70,
            dribbling = 65, defending = 76, physical = 81, stamina = 78, marketValue = 5_000_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Thamsanqa Mkhize", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 38, overall = 75, pace = 73, shooting = 55, passing = 71,
            dribbling = 70, defending = 75, physical = 75, stamina = 75, marketValue = 2_500_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Nathan Fasika", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 27, nationality = "DR Congo", overall = 78, pace = 74, shooting = 46, passing = 71,
            dribbling = 66, defending = 79, physical = 85, stamina = 83, marketValue = 12_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Taahir Goedeman", position = PlayerPosition.CM,
            jerseyNumber = 27, age = 27, overall = 78, pace = 79, shooting = 75, passing = 80,
            dribbling = 81, defending = 73, physical = 75, stamina = 85, marketValue = 13_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Fortune Makaringe", position = PlayerPosition.CAM,
            jerseyNumber = 11, age = 33, overall = 76, pace = 76, shooting = 74, passing = 79,
            dribbling = 81, defending = 63, physical = 73, stamina = 80, marketValue = 7_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Jaedin Rhodes", position = PlayerPosition.RW,
            jerseyNumber = 33, age = 23, overall = 80, pace = 89, shooting = 78, passing = 78,
            dribbling = 85, defending = 55, physical = 73, stamina = 87, marketValue = 18_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 4, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Haashim Domingo", position = PlayerPosition.CM,
            jerseyNumber = 10, age = 31, overall = 78, pace = 76, shooting = 74, passing = 81,
            dribbling = 81, defending = 70, physical = 74, stamina = 82, marketValue = 11_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Amadou Soukouna", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 34, nationality = "France", overall = 76, pace = 77, shooting = 79, passing = 71,
            dribbling = 75, defending = 47, physical = 79, stamina = 78, marketValue = 6_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Prins Tjiueza", position = PlayerPosition.LW,
            jerseyNumber = 7, age = 24, nationality = "Namibia", overall = 79, pace = 88, shooting = 78, passing = 76,
            dribbling = 83, defending = 53, physical = 73, stamina = 85, marketValue = 15_000_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        // Bench
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Bongani Mpandle", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 34, overall = 73, pace = 53, shooting = 22, passing = 64,
            dribbling = 50, defending = 74, physical = 75, stamina = 76, marketValue = 2_500_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Patrick Fisher", position = PlayerPosition.RB,
            jerseyNumber = 22, age = 25, overall = 75, pace = 83, shooting = 55, passing = 71,
            dribbling = 73, defending = 75, physical = 75, stamina = 83, marketValue = 6_500_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Luphumlo Sifumba", position = PlayerPosition.CM,
            jerseyNumber = 24, age = 21, overall = 76, pace = 82, shooting = 72, passing = 76,
            dribbling = 78, defending = 69, physical = 72, stamina = 84, marketValue = 10_000_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 4, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Darwin Gonzalez", position = PlayerPosition.LW,
            jerseyNumber = 20, age = 32, nationality = "Venezuela", overall = 76, pace = 82, shooting = 75, passing = 74,
            dribbling = 78, defending = 51, physical = 71, stamina = 78, marketValue = 6_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 1, isStartingEleven = false
        )
    )

    private fun generateMagesiSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Elvis Chipezeze", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 36, nationality = "Zimbabwe", overall = 80, pace = 60, shooting = 25, passing = 73,
            dribbling = 55, defending = 81, physical = 83, stamina = 85, marketValue = 12_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 2, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Mzwandile Buthelezi", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 28, overall = 76, pace = 80, shooting = 52, passing = 71,
            dribbling = 72, defending = 77, physical = 76, stamina = 84, marketValue = 7_500_000L,
            weeklyWage = 48_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Delano Abrahams", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 27, overall = 78, pace = 74, shooting = 58, passing = 73,
            dribbling = 68, defending = 79, physical = 83, stamina = 85, marketValue = 11_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Limbikani Mzava", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 32, nationality = "Malawi", overall = 77, pace = 69, shooting = 50, passing = 71,
            dribbling = 65, defending = 78, physical = 83, stamina = 79, marketValue = 8_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "John Mokone", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 26, overall = 76, pace = 81, shooting = 55, passing = 72,
            dribbling = 72, defending = 76, physical = 75, stamina = 84, marketValue = 7_500_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Samuel Darpoh", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 28, nationality = "Ghana", overall = 77, pace = 74, shooting = 63, passing = 77,
            dribbling = 75, defending = 79, physical = 81, stamina = 86, marketValue = 9_500_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Deolin Mekoa", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 33, overall = 76, pace = 75, shooting = 72, passing = 78,
            dribbling = 77, defending = 70, physical = 74, stamina = 80, marketValue = 6_500_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Gift Motupa", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 32, overall = 77, pace = 77, shooting = 79, passing = 77,
            dribbling = 78, defending = 54, physical = 76, stamina = 78, marketValue = 8_500_000L,
            weeklyWage = 65_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Tshepo Kakora", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 26, overall = 78, pace = 88, shooting = 77, passing = 75,
            dribbling = 83, defending = 54, physical = 73, stamina = 86, marketValue = 12_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Wonderboy Makhubu", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 29, overall = 78, pace = 83, shooting = 80, passing = 70,
            dribbling = 76, defending = 50, physical = 83, stamina = 84, marketValue = 11_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Edmore Chirambadare", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 34, nationality = "Zimbabwe", overall = 76, pace = 82, shooting = 77, passing = 76,
            dribbling = 79, defending = 51, physical = 73, stamina = 78, marketValue = 6_000_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        // Bench
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Bongani Manavhela", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 33, overall = 72, pace = 54, shooting = 20, passing = 62,
            dribbling = 50, defending = 72, physical = 74, stamina = 75, marketValue = 2_500_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Tumelo Bodibe", position = PlayerPosition.CB,
            jerseyNumber = 14, age = 25, overall = 74, pace = 73, shooting = 44, passing = 69,
            dribbling = 65, defending = 75, physical = 77, stamina = 81, marketValue = 5_500_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Kgaogelo Sekgota", position = PlayerPosition.RW,
            jerseyNumber = 17, age = 29, overall = 77, pace = 89, shooting = 74, passing = 74,
            dribbling = 84, defending = 50, physical = 71, stamina = 81, marketValue = 9_500_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Rhulani Manzini", position = PlayerPosition.ST,
            jerseyNumber = 19, age = 37, overall = 73, pace = 71, shooting = 77, passing = 65,
            dribbling = 69, defending = 44, physical = 82, stamina = 72, marketValue = 2_500_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 1, isStartingEleven = false
        )
    )

    private fun generatePolokwaneCitySquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Manuel Sapunga", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 34, nationality = "Equatorial Guinea", overall = 78, pace = 57, shooting = 24, passing = 72,
            dribbling = 52, defending = 79, physical = 78, stamina = 81, marketValue = 8_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Thabang Matuludi", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 27, overall = 79, pace = 86, shooting = 59, passing = 75,
            dribbling = 77, defending = 78, physical = 77, stamina = 87, marketValue = 15_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Bulelani Nikani", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 33, overall = 77, pace = 70, shooting = 46, passing = 70,
            dribbling = 65, defending = 79, physical = 83, stamina = 80, marketValue = 7_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Lebohang Nkaki", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 32, overall = 76, pace = 69, shooting = 44, passing = 69,
            dribbling = 63, defending = 78, physical = 81, stamina = 79, marketValue = 6_000_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Langelihle Ndlovu", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 25, overall = 76, pace = 83, shooting = 55, passing = 73,
            dribbling = 74, defending = 76, physical = 75, stamina = 85, marketValue = 8_500_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Manuel Kambala", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 34, nationality = "Mozambique", overall = 77, pace = 70, shooting = 67, passing = 76,
            dribbling = 73, defending = 78, physical = 83, stamina = 84, marketValue = 7_500_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Ndamulelo Maphangule", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 27, overall = 78, pace = 78, shooting = 73, passing = 79,
            dribbling = 79, defending = 73, physical = 77, stamina = 86, marketValue = 12_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Cole Alexander", position = PlayerPosition.CM,
            jerseyNumber = 17, age = 37, overall = 75, pace = 67, shooting = 69, passing = 77,
            dribbling = 74, defending = 74, physical = 75, stamina = 76, marketValue = 3_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Oswin Appollis", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 24, overall = 84, pace = 90, shooting = 83, passing = 84,
            dribbling = 89, defending = 56, physical = 75, stamina = 89, marketValue = 32_000_000L,
            weeklyWage = 90_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Puleng Marema", position = PlayerPosition.ST,
            jerseyNumber = 10, age = 34, overall = 75, pace = 76, shooting = 77, passing = 72,
            dribbling = 75, defending = 51, physical = 77, stamina = 79, marketValue = 5_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Mokibelo Ramabu", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 28, overall = 76, pace = 85, shooting = 74, passing = 73,
            dribbling = 80, defending = 52, physical = 74, stamina = 83, marketValue = 8_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        // Bench
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Lindokuhle Mathebula", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 30, overall = 72, pace = 55, shooting = 20, passing = 64,
            dribbling = 50, defending = 73, physical = 74, stamina = 77, marketValue = 3_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Stevens Goovadia", position = PlayerPosition.CAM,
            jerseyNumber = 20, age = 26, overall = 75, pace = 80, shooting = 74, passing = 76,
            dribbling = 78, defending = 54, physical = 73, stamina = 81, marketValue = 7_000_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Hlayisi Chauke", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 27, overall = 76, pace = 82, shooting = 77, passing = 69,
            dribbling = 75, defending = 48, physical = 81, stamina = 83, marketValue = 8_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Simphiwe Tshabalala", position = PlayerPosition.LB,
            jerseyNumber = 12, age = 24, overall = 74, pace = 82, shooting = 50, passing = 71,
            dribbling = 72, defending = 74, physical = 74, stamina = 83, marketValue = 5_500_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 3, isStartingEleven = false
        )
    )

    private fun generateChippaSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Stanley Nwabali", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 30, nationality = "Nigeria", overall = 83, pace = 64, shooting = 28, passing = 79,
            dribbling = 59, defending = 84, physical = 85, stamina = 87, marketValue = 28_000_000L,
            weeklyWage = 100_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Craig Martin", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 32, overall = 77, pace = 87, shooting = 66, passing = 74,
            dribbling = 78, defending = 75, physical = 76, stamina = 86, marketValue = 9_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Justice Chabalala", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 34, overall = 77, pace = 70, shooting = 45, passing = 71,
            dribbling = 64, defending = 79, physical = 85, stamina = 80, marketValue = 7_500_000L,
            weeklyWage = 65_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Roscoe Pietersen", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 36, overall = 75, pace = 65, shooting = 50, passing = 70,
            dribbling = 62, defending = 77, physical = 82, stamina = 75, marketValue = 3_500_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Malebogo Modise", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 27, overall = 77, pace = 84, shooting = 59, passing = 75,
            dribbling = 77, defending = 76, physical = 76, stamina = 86, marketValue = 10_500_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Baraka Majogoro", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 29, nationality = "Tanzania", overall = 76, pace = 73, shooting = 64, passing = 76,
            dribbling = 75, defending = 78, physical = 82, stamina = 85, marketValue = 8_500_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Sinoxolo Kwayiba", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 26, overall = 80, pace = 84, shooting = 79, passing = 80,
            dribbling = 83, defending = 72, physical = 78, stamina = 88, marketValue = 18_000_000L,
            weeklyWage = 70_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Ayabulela Konqobe", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 30, overall = 76, pace = 76, shooting = 74, passing = 79,
            dribbling = 78, defending = 62, physical = 74, stamina = 81, marketValue = 7_500_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Aviwe Mqoqi", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 25, overall = 76, pace = 87, shooting = 73, passing = 73,
            dribbling = 80, defending = 52, physical = 73, stamina = 85, marketValue = 9_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Bienvenu Eva Nga", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 33, nationality = "Cameroon", overall = 78, pace = 81, shooting = 81, passing = 70,
            dribbling = 76, defending = 51, physical = 86, stamina = 80, marketValue = 10_000_000L,
            weeklyWage = 75_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Andile Mbenyane", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 38, overall = 74, pace = 73, shooting = 75, passing = 75,
            dribbling = 76, defending = 53, physical = 73, stamina = 74, marketValue = 2_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        // Bench
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Darren Johnson", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 29, overall = 72, pace = 56, shooting = 22, passing = 66,
            dribbling = 50, defending = 73, physical = 74, stamina = 77, marketValue = 3_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Azola Matrose", position = PlayerPosition.LW,
            jerseyNumber = 17, age = 23, overall = 77, pace = 89, shooting = 75, passing = 74,
            dribbling = 83, defending = 51, physical = 71, stamina = 85, marketValue = 12_000_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 3, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Elmo Kambindu", position = PlayerPosition.ST,
            jerseyNumber = 18, age = 33, nationality = "Namibia", overall = 75, pace = 77, shooting = 76, passing = 67,
            dribbling = 73, defending = 47, physical = 81, stamina = 78, marketValue = 5_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Thabang Molaoa", position = PlayerPosition.RB,
            jerseyNumber = 20, age = 25, overall = 74, pace = 82, shooting = 53, passing = 70,
            dribbling = 73, defending = 74, physical = 74, stamina = 83, marketValue = 6_000_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = false
        )
    )


    private fun generateGoldenArrowsSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Ismail Watenga", position = PlayerPosition.GK,
            jerseyNumber = 36, age = 30, nationality = "Uganda", overall = 78, pace = 60, shooting = 25, passing = 72,
            dribbling = 55, defending = 78, physical = 76, stamina = 82, marketValue = 10_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Thabani Zuke", position = PlayerPosition.RB,
            jerseyNumber = 15, age = 27, overall = 76, pace = 80, shooting = 52, passing = 72,
            dribbling = 72, defending = 76, physical = 77, stamina = 84, marketValue = 9_000_000L,
            weeklyWage = 48_000L, contractYearsRemaining = 2, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Gladwin Shitolo", position = PlayerPosition.CB,
            jerseyNumber = 20, age = 35, overall = 77, pace = 65, shooting = 55, passing = 74,
            dribbling = 68, defending = 78, physical = 80, stamina = 78, marketValue = 6_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Themba Mantshiyane", position = PlayerPosition.CB,
            jerseyNumber = 29, age = 28, overall = 75, pace = 71, shooting = 48, passing = 69,
            dribbling = 65, defending = 76, physical = 79, stamina = 82, marketValue = 7_500_000L,
            weeklyWage = 42_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Sbonelo Cele", position = PlayerPosition.LB,
            jerseyNumber = 30, age = 24, overall = 76, pace = 83, shooting = 58, passing = 73,
            dribbling = 74, defending = 75, physical = 74, stamina = 85, marketValue = 8_500_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Velemseni Ndwandwe", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 29, overall = 77, pace = 74, shooting = 70, passing = 77,
            dribbling = 75, defending = 76, physical = 78, stamina = 85, marketValue = 10_000_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Lungelo Dube", position = PlayerPosition.CM,
            jerseyNumber = 23, age = 29, overall = 75, pace = 72, shooting = 68, passing = 76,
            dribbling = 74, defending = 75, physical = 77, stamina = 84, marketValue = 7_500_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Angelo Van Rooi", position = PlayerPosition.CAM,
            jerseyNumber = 17, age = 23, overall = 75, pace = 82, shooting = 74, passing = 75,
            dribbling = 79, defending = 48, physical = 70, stamina = 82, marketValue = 8_000_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Nduduzo Sibiya", position = PlayerPosition.RW,
            jerseyNumber = 11, age = 30, overall = 78, pace = 83, shooting = 77, passing = 79,
            dribbling = 82, defending = 54, physical = 70, stamina = 83, marketValue = 11_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Knox Mutizwa", position = PlayerPosition.ST,
            jerseyNumber = 18, age = 32, nationality = "Zimbabwe", overall = 78, pace = 79, shooting = 80, passing = 73,
            dribbling = 76, defending = 45, physical = 79, stamina = 80, marketValue = 10_500_000L,
            weeklyWage = 65_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Kagiso Malinga", position = PlayerPosition.LW,
            jerseyNumber = 7, age = 29, overall = 76, pace = 84, shooting = 76, passing = 72,
            dribbling = 78, defending = 50, physical = 74, stamina = 82, marketValue = 8_500_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Sifiso Mlungwana", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 27, overall = 74, pace = 58, shooting = 22, passing = 68,
            dribbling = 50, defending = 75, physical = 74, stamina = 80, marketValue = 6_000_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Nhlanhla Zwane", position = PlayerPosition.CM,
            jerseyNumber = 27, age = 26, overall = 74, pace = 73, shooting = 69, passing = 74,
            dribbling = 74, defending = 71, physical = 73, stamina = 81, marketValue = 6_000_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Brandon Parusnath", position = PlayerPosition.CAM,
            jerseyNumber = 24, age = 29, overall = 74, pace = 75, shooting = 72, passing = 75,
            dribbling = 76, defending = 52, physical = 70, stamina = 80, marketValue = 6_000_000L,
            weeklyWage = 38_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Ryan Moon", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 29, overall = 75, pace = 78, shooting = 76, passing = 70,
            dribbling = 73, defending = 48, physical = 78, stamina = 80, marketValue = 7_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 2, isStartingEleven = false
        )
    )

    private fun generateRichardsBaySquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Salim Magoola", position = PlayerPosition.GK,
            jerseyNumber = 80, age = 29, nationality = "Uganda", overall = 78, pace = 62, shooting = 25, passing = 70,
            dribbling = 55, defending = 79, physical = 78, stamina = 84, marketValue = 10_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Romario Dlamini", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 26, overall = 75, pace = 82, shooting = 50, passing = 70,
            dribbling = 71, defending = 75, physical = 75, stamina = 84, marketValue = 7_500_000L,
            weeklyWage = 38_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Simphiwe Mcineka", position = PlayerPosition.CB,
            jerseyNumber = 35, age = 27, overall = 76, pace = 69, shooting = 45, passing = 71,
            dribbling = 64, defending = 77, physical = 81, stamina = 82, marketValue = 8_000_000L,
            weeklyWage = 42_000L, contractYearsRemaining = 2, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Keagan Allan", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 25, overall = 76, pace = 72, shooting = 48, passing = 72,
            dribbling = 66, defending = 77, physical = 80, stamina = 83, marketValue = 8_500_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Lwandile Mabuya", position = PlayerPosition.LB,
            jerseyNumber = 25, age = 24, overall = 74, pace = 81, shooting = 52, passing = 70,
            dribbling = 72, defending = 74, physical = 73, stamina = 84, marketValue = 6_500_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Tlakusani Mthethwa", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 33, overall = 76, pace = 70, shooting = 62, passing = 75,
            dribbling = 72, defending = 77, physical = 80, stamina = 82, marketValue = 7_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Thabani Dube", position = PlayerPosition.CM,
            jerseyNumber = 5, age = 33, overall = 75, pace = 71, shooting = 60, passing = 74,
            dribbling = 70, defending = 76, physical = 78, stamina = 80, marketValue = 6_000_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Sanele Barns", position = PlayerPosition.CAM,
            jerseyNumber = 11, age = 28, overall = 77, pace = 84, shooting = 75, passing = 77,
            dribbling = 80, defending = 54, physical = 72, stamina = 85, marketValue = 11_000_000L,
            weeklyWage = 52_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Luvuyo Memela", position = PlayerPosition.RW,
            jerseyNumber = 10, age = 37, overall = 76, pace = 74, shooting = 78, passing = 80,
            dribbling = 79, defending = 50, physical = 68, stamina = 75, marketValue = 4_500_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Thabiso Kutumela", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 32, overall = 77, pace = 82, shooting = 79, passing = 74,
            dribbling = 77, defending = 48, physical = 76, stamina = 81, marketValue = 9_500_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Somila Ntsundwana", position = PlayerPosition.LW,
            jerseyNumber = 45, age = 28, overall = 75, pace = 83, shooting = 74, passing = 71,
            dribbling = 76, defending = 52, physical = 76, stamina = 82, marketValue = 7_500_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Ian Otieno", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 31, nationality = "Kenya", overall = 75, pace = 60, shooting = 24, passing = 68,
            dribbling = 52, defending = 76, physical = 76, stamina = 81, marketValue = 6_500_000L,
            weeklyWage = 38_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Ntsikelelo Nyauza", position = PlayerPosition.CB,
            jerseyNumber = 3, age = 35, overall = 74, pace = 66, shooting = 44, passing = 69,
            dribbling = 63, defending = 76, physical = 79, stamina = 77, marketValue = 4_500_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Justice Figuareido", position = PlayerPosition.LW,
            jerseyNumber = 22, age = 27, nationality = "Eswatini", overall = 74, pace = 84, shooting = 72, passing = 69,
            dribbling = 76, defending = 46, physical = 72, stamina = 81, marketValue = 6_000_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Yanela Mbuthuma", position = PlayerPosition.ST,
            jerseyNumber = 19, age = 23, overall = 74, pace = 80, shooting = 75, passing = 65,
            dribbling = 73, defending = 44, physical = 78, stamina = 81, marketValue = 6_500_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 3, isStartingEleven = false
        )
    )

    private fun generateRoyalAMSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Hugo Nyame", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 38, nationality = "Cameroon", overall = 77, pace = 58, shooting = 28, passing = 72,
            dribbling = 54, defending = 78, physical = 79, stamina = 78, marketValue = 6_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Zukile Mkhize", position = PlayerPosition.RB,
            jerseyNumber = 28, age = 31, overall = 75, pace = 80, shooting = 52, passing = 71,
            dribbling = 72, defending = 75, physical = 76, stamina = 83, marketValue = 7_000_000L,
            weeklyWage = 42_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Lesego Manganyi", position = PlayerPosition.CB,
            jerseyNumber = 14, age = 34, overall = 76, pace = 67, shooting = 50, passing = 72,
            dribbling = 64, defending = 78, physical = 82, stamina = 80, marketValue = 6_500_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Philani Cele", position = PlayerPosition.CB,
            jerseyNumber = 24, age = 33, overall = 75, pace = 68, shooting = 46, passing = 70,
            dribbling = 63, defending = 76, physical = 80, stamina = 80, marketValue = 6_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Thabo Matlaba", position = PlayerPosition.LB,
            jerseyNumber = 13, age = 37, overall = 77, pace = 76, shooting = 74, passing = 78,
            dribbling = 77, defending = 76, physical = 75, stamina = 78, marketValue = 5_000_000L,
            weeklyWage = 65_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Kabelo Mahlasela", position = PlayerPosition.CAM,
            jerseyNumber = 12, age = 34, overall = 77, pace = 80, shooting = 75, passing = 80,
            dribbling = 82, defending = 52, physical = 68, stamina = 80, marketValue = 8_000_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Siphesihle Msomi", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 29, overall = 75, pace = 73, shooting = 68, passing = 76,
            dribbling = 74, defending = 74, physical = 76, stamina = 83, marketValue = 7_500_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Jeffrey Dlamini", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 27, overall = 74, pace = 72, shooting = 60, passing = 73,
            dribbling = 71, defending = 76, physical = 78, stamina = 83, marketValue = 6_500_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Tshepo Rikhotso", position = PlayerPosition.RW,
            jerseyNumber = 4, age = 33, overall = 75, pace = 79, shooting = 72, passing = 73,
            dribbling = 75, defending = 56, physical = 74, stamina = 81, marketValue = 6_500_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Motebang Sera", position = PlayerPosition.ST,
            jerseyNumber = 33, age = 30, nationality = "Lesotho", overall = 77, pace = 81, shooting = 79, passing = 70,
            dribbling = 75, defending = 46, physical = 79, stamina = 81, marketValue = 9_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Mxolisi Macuphu", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 36, overall = 76, pace = 72, shooting = 78, passing = 72,
            dribbling = 74, defending = 50, physical = 84, stamina = 77, marketValue = 5_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Mondli Mpoto", position = PlayerPosition.GK,
            jerseyNumber = 25, age = 27, overall = 74, pace = 60, shooting = 22, passing = 68,
            dribbling = 52, defending = 75, physical = 74, stamina = 80, marketValue = 5_500_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Levy Mashiane", position = PlayerPosition.LW,
            jerseyNumber = 17, age = 29, overall = 74, pace = 82, shooting = 72, passing = 70,
            dribbling = 76, defending = 48, physical = 71, stamina = 81, marketValue = 6_000_000L,
            weeklyWage = 38_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Ruzaigh Gamildien", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 36, overall = 75, pace = 74, shooting = 77, passing = 77,
            dribbling = 76, defending = 48, physical = 71, stamina = 76, marketValue = 4_500_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Sedwyn George", position = PlayerPosition.ST,
            jerseyNumber = 21, age = 34, overall = 74, pace = 76, shooting = 75, passing = 68,
            dribbling = 72, defending = 45, physical = 78, stamina = 78, marketValue = 4_500_000L,
            weeklyWage = 38_000L, contractYearsRemaining = 1, isStartingEleven = false
        )
    )

    private fun generateMarumoGallantsSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Washington Arubi", position = PlayerPosition.GK,
            jerseyNumber = 36, age = 39, nationality = "Zimbabwe", overall = 77, pace = 56, shooting = 24, passing = 70,
            dribbling = 52, defending = 78, physical = 77, stamina = 77, marketValue = 4_500_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Mpho Mvelase", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 36, overall = 75, pace = 77, shooting = 55, passing = 72,
            dribbling = 73, defending = 75, physical = 75, stamina = 79, marketValue = 4_500_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Lebo Mabotja", position = PlayerPosition.LB,
            jerseyNumber = 24, age = 33, overall = 75, pace = 79, shooting = 58, passing = 73,
            dribbling = 74, defending = 74, physical = 74, stamina = 81, marketValue = 5_500_000L,
            weeklyWage = 42_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Sikhumbuzo Notshe", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 28, overall = 75, pace = 70, shooting = 44, passing = 69,
            dribbling = 63, defending = 76, physical = 81, stamina = 82, marketValue = 7_000_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Tshepo Gumede", position = PlayerPosition.CB,
            jerseyNumber = 29, age = 34, overall = 75, pace = 67, shooting = 48, passing = 71,
            dribbling = 65, defending = 76, physical = 80, stamina = 79, marketValue = 5_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Edgar Manaka", position = PlayerPosition.CDM,
            jerseyNumber = 10, age = 36, overall = 76, pace = 70, shooting = 68, passing = 77,
            dribbling = 74, defending = 76, physical = 78, stamina = 79, marketValue = 5_000_000L,
            weeklyWage = 50_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Celimpilo Ngema", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 27, overall = 76, pace = 76, shooting = 72, passing = 77,
            dribbling = 78, defending = 68, physical = 74, stamina = 84, marketValue = 9_000_000L,
            weeklyWage = 48_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Monnapule Saleng", position = PlayerPosition.RW,
            jerseyNumber = 14, age = 27, overall = 76, pace = 85, shooting = 75, passing = 74,
            dribbling = 80, defending = 52, physical = 72, stamina = 83, marketValue = 9_500_000L,
            weeklyWage = 48_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Ranga Chivaviro", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 33, overall = 77, pace = 78, shooting = 80, passing = 69,
            dribbling = 74, defending = 48, physical = 84, stamina = 81, marketValue = 9_500_000L,
            weeklyWage = 60_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Daniel Msendami", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 25, nationality = "Zimbabwe", overall = 76, pace = 86, shooting = 74, passing = 74,
            dribbling = 81, defending = 50, physical = 71, stamina = 84, marketValue = 9_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Phathutshedzo Nange", position = PlayerPosition.CAM,
            jerseyNumber = 17, age = 33, overall = 76, pace = 74, shooting = 76, passing = 77,
            dribbling = 75, defending = 66, physical = 78, stamina = 81, marketValue = 7_000_000L,
            weeklyWage = 55_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Nicholas Mlambo", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 26, overall = 73, pace = 58, shooting = 20, passing = 66,
            dribbling = 48, defending = 74, physical = 73, stamina = 78, marketValue = 4_500_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Lucky Mohomi", position = PlayerPosition.CM,
            jerseyNumber = 15, age = 34, overall = 74, pace = 70, shooting = 72, passing = 75,
            dribbling = 73, defending = 65, physical = 72, stamina = 78, marketValue = 4_500_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Joseph Malongoane", position = PlayerPosition.RW,
            jerseyNumber = 21, age = 37, overall = 74, pace = 75, shooting = 71, passing = 73,
            dribbling = 75, defending = 52, physical = 68, stamina = 75, marketValue = 3_500_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Thabiso Mnyamane", position = PlayerPosition.ST,
            jerseyNumber = 19, age = 33, overall = 74, pace = 76, shooting = 75, passing = 72,
            dribbling = 74, defending = 46, physical = 74, stamina = 78, marketValue = 5_000_000L,
            weeklyWage = 42_000L, contractYearsRemaining = 1, isStartingEleven = false
        )
    )

    private fun generateCTSpursSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Neil Boshoff", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 29, overall = 75, pace = 58, shooting = 22, passing = 69,
            dribbling = 50, defending = 76, physical = 76, stamina = 80, marketValue = 6_500_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Jarrod Moroole", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 33, overall = 74, pace = 78, shooting = 54, passing = 71,
            dribbling = 71, defending = 74, physical = 75, stamina = 81, marketValue = 5_000_000L,
            weeklyWage = 38_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Rushwin Dortley", position = PlayerPosition.CB,
            jerseyNumber = 3, age = 23, overall = 76, pace = 77, shooting = 48, passing = 73,
            dribbling = 68, defending = 77, physical = 80, stamina = 83, marketValue = 9_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Logan Brown", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 26, overall = 73, pace = 71, shooting = 44, passing = 68,
            dribbling = 63, defending = 74, physical = 78, stamina = 81, marketValue = 5_500_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Cohen Stander", position = PlayerPosition.LB,
            jerseyNumber = 5, age = 25, overall = 74, pace = 82, shooting = 52, passing = 70,
            dribbling = 72, defending = 73, physical = 73, stamina = 83, marketValue = 6_000_000L,
            weeklyWage = 34_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Chumani Butsaka", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 24, overall = 76, pace = 83, shooting = 74, passing = 76,
            dribbling = 80, defending = 50, physical = 70, stamina = 84, marketValue = 9_500_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Liam Bern", position = PlayerPosition.CDM,
            jerseyNumber = 8, age = 23, overall = 74, pace = 74, shooting = 62, passing = 74,
            dribbling = 73, defending = 75, physical = 77, stamina = 84, marketValue = 6_500_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Michael Morton", position = PlayerPosition.CM,
            jerseyNumber = 6, age = 36, overall = 74, pace = 68, shooting = 64, passing = 75,
            dribbling = 70, defending = 75, physical = 78, stamina = 78, marketValue = 4_000_000L,
            weeklyWage = 42_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Ashley Cupido", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 24, overall = 77, pace = 85, shooting = 79, passing = 70,
            dribbling = 77, defending = 46, physical = 79, stamina = 84, marketValue = 12_000_000L,
            weeklyWage = 52_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Therlo Moosa", position = PlayerPosition.ST,
            jerseyNumber = 11, age = 30, overall = 75, pace = 78, shooting = 77, passing = 68,
            dribbling = 73, defending = 45, physical = 81, stamina = 80, marketValue = 7_000_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Luke Baartman", position = PlayerPosition.RW,
            jerseyNumber = 17, age = 19, overall = 75, pace = 88, shooting = 74, passing = 71,
            dribbling = 81, defending = 42, physical = 68, stamina = 85, marketValue = 10_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 4, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Zama Dlamini", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 33, overall = 72, pace = 56, shooting = 20, passing = 65,
            dribbling = 46, defending = 73, physical = 74, stamina = 77, marketValue = 3_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Keenan Phillips", position = PlayerPosition.RB,
            jerseyNumber = 14, age = 25, overall = 74, pace = 83, shooting = 52, passing = 70,
            dribbling = 72, defending = 73, physical = 74, stamina = 83, marketValue = 6_500_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Siphesihle Maduna", position = PlayerPosition.CAM,
            jerseyNumber = 15, age = 25, overall = 74, pace = 80, shooting = 72, passing = 75,
            dribbling = 78, defending = 48, physical = 68, stamina = 82, marketValue = 6_500_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Boitumelo Radiopane", position = PlayerPosition.ST,
            jerseyNumber = 18, age = 23, overall = 75, pace = 84, shooting = 78, passing = 69,
            dribbling = 76, defending = 44, physical = 76, stamina = 83, marketValue = 8_000_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 2, isStartingEleven = false
        )
    )

    private fun generateBarokaSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Katlego Molefe", position = PlayerPosition.GK,
            jerseyNumber = 30, age = 27, overall = 73, pace = 58, shooting = 20, passing = 67,
            dribbling = 48, defending = 74, physical = 75, stamina = 80, marketValue = 5_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Ananias Gebhardt", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 36, nationality = "Namibia", overall = 74, pace = 74, shooting = 58, passing = 72,
            dribbling = 71, defending = 75, physical = 77, stamina = 78, marketValue = 4_000_000L,
            weeklyWage = 38_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Vusi Sibiya", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 30, overall = 74, pace = 71, shooting = 46, passing = 69,
            dribbling = 64, defending = 75, physical = 80, stamina = 81, marketValue = 5_500_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Sbonelo Khubeka", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 26, overall = 73, pace = 70, shooting = 44, passing = 68,
            dribbling = 62, defending = 74, physical = 79, stamina = 81, marketValue = 5_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Bonginkosi Makume", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 28, overall = 73, pace = 79, shooting = 50, passing = 69,
            dribbling = 70, defending = 74, physical = 75, stamina = 82, marketValue = 5_000_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Manuel Kambala", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 33, nationality = "Mozambique", overall = 74, pace = 71, shooting = 64, passing = 74,
            dribbling = 71, defending = 76, physical = 81, stamina = 82, marketValue = 5_000_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Kagiso Selemela", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 27, overall = 73, pace = 74, shooting = 68, passing = 74,
            dribbling = 75, defending = 69, physical = 73, stamina = 82, marketValue = 5_500_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Dan Ndhlovu", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 25, overall = 74, pace = 80, shooting = 72, passing = 75,
            dribbling = 78, defending = 48, physical = 68, stamina = 83, marketValue = 6_000_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Thuso Mogale", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 24, overall = 74, pace = 85, shooting = 73, passing = 71,
            dribbling = 79, defending = 46, physical = 69, stamina = 83, marketValue = 6_500_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Richard Mbulu", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 31, nationality = "Malawi", overall = 75, pace = 80, shooting = 77, passing = 68,
            dribbling = 73, defending = 48, physical = 82, stamina = 81, marketValue = 6_500_000L,
            weeklyWage = 42_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Kagiso Mphahlele", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 23, overall = 73, pace = 84, shooting = 72, passing = 69,
            dribbling = 77, defending = 45, physical = 68, stamina = 83, marketValue = 5_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Oscarine Masuluke", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 32, overall = 74, pace = 60, shooting = 35, passing = 68,
            dribbling = 50, defending = 75, physical = 80, stamina = 80, marketValue = 5_000_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Vusi Masiya", position = PlayerPosition.CM,
            jerseyNumber = 15, age = 25, overall = 72, pace = 72, shooting = 66, passing = 72,
            dribbling = 73, defending = 68, physical = 72, stamina = 81, marketValue = 4_500_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Tshepo Mokhabi", position = PlayerPosition.LW,
            jerseyNumber = 17, age = 28, overall = 72, pace = 82, shooting = 70, passing = 69,
            dribbling = 75, defending = 45, physical = 69, stamina = 80, marketValue = 4_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Thabiso Brown", position = PlayerPosition.ST,
            jerseyNumber = 19, age = 29, nationality = "Lesotho", overall = 73, pace = 78, shooting = 75, passing = 65,
            dribbling = 72, defending = 44, physical = 78, stamina = 80, marketValue = 5_000_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = false
        )
    )

    private fun generateBlackLeopardsSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Rotshidzwa Muleka", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 33, overall = 73, pace = 57, shooting = 22, passing = 67,
            dribbling = 48, defending = 74, physical = 75, stamina = 80, marketValue = 4_500_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Kenneth Nthatheni", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 32, overall = 74, pace = 69, shooting = 45, passing = 70,
            dribbling = 64, defending = 75, physical = 81, stamina = 81, marketValue = 5_000_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Edwin Gyimah", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 34, nationality = "Ghana", overall = 74, pace = 68, shooting = 52, passing = 72,
            dribbling = 66, defending = 76, physical = 83, stamina = 80, marketValue = 4_500_000L,
            weeklyWage = 42_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Khuliso Mudau Jr", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 24, overall = 73, pace = 82, shooting = 50, passing = 70,
            dribbling = 72, defending = 73, physical = 74, stamina = 84, marketValue = 5_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Pentjie Zulu", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 35, overall = 73, pace = 75, shooting = 56, passing = 71,
            dribbling = 71, defending = 73, physical = 74, stamina = 78, marketValue = 3_500_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Donald Makgetlwa", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 28, overall = 73, pace = 72, shooting = 62, passing = 74,
            dribbling = 72, defending = 75, physical = 78, stamina = 82, marketValue = 5_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Meshack Maphangule", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 33, overall = 74, pace = 72, shooting = 70, passing = 76,
            dribbling = 74, defending = 68, physical = 75, stamina = 80, marketValue = 4_500_000L,
            weeklyWage = 36_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Rafick Namwera", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 31, nationality = "Malawi", overall = 74, pace = 78, shooting = 73, passing = 76,
            dribbling = 77, defending = 54, physical = 72, stamina = 81, marketValue = 5_500_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Tikirison Tikane", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 25, overall = 73, pace = 85, shooting = 71, passing = 70,
            dribbling = 78, defending = 45, physical = 68, stamina = 83, marketValue = 5_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Mwape Musonda", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 34, nationality = "Zambia", overall = 76, pace = 77, shooting = 79, passing = 68,
            dribbling = 74, defending = 48, physical = 84, stamina = 79, marketValue = 6_500_000L,
            weeklyWage = 48_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Thembisani Nevhulamba", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 32, overall = 73, pace = 82, shooting = 73, passing = 69,
            dribbling = 76, defending = 46, physical = 73, stamina = 80, marketValue = 4_500_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Mashudu Makhavhu", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 25, overall = 71, pace = 56, shooting = 18, passing = 64,
            dribbling = 45, defending = 72, physical = 72, stamina = 78, marketValue = 3_500_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Tumisang Khunou", position = PlayerPosition.CB,
            jerseyNumber = 14, age = 27, overall = 72, pace = 68, shooting = 42, passing = 66,
            dribbling = 60, defending = 73, physical = 77, stamina = 80, marketValue = 4_000_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Kamohelo Mahlatsi", position = PlayerPosition.CAM,
            jerseyNumber = 15, age = 27, overall = 73, pace = 80, shooting = 71, passing = 74,
            dribbling = 77, defending = 48, physical = 68, stamina = 81, marketValue = 5_000_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Bethuel Muzeu", position = PlayerPosition.ST,
            jerseyNumber = 18, age = 25, nationality = "Namibia", overall = 74, pace = 82, shooting = 76, passing = 66,
            dribbling = 74, defending = 44, physical = 79, stamina = 82, marketValue = 6_000_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = false
        )
    )

    private fun generateAmatuksSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Edward Maova", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 31, nationality = "Namibia", overall = 74, pace = 58, shooting = 22, passing = 68,
            dribbling = 50, defending = 75, physical = 76, stamina = 81, marketValue = 5_500_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Kegan Johannes", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 25, overall = 75, pace = 82, shooting = 54, passing = 72,
            dribbling = 73, defending = 75, physical = 76, stamina = 84, marketValue = 7_500_000L,
            weeklyWage = 38_000L, contractYearsRemaining = 2, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Athenkosi Dlala", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 28, overall = 74, pace = 70, shooting = 46, passing = 70,
            dribbling = 65, defending = 75, physical = 80, stamina = 82, marketValue = 6_000_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Dunisani Sibiya", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 26, overall = 73, pace = 71, shooting = 44, passing = 68,
            dribbling = 63, defending = 74, physical = 79, stamina = 81, marketValue = 5_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Siphamandla Ncanana", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 25, overall = 73, pace = 80, shooting = 52, passing = 70,
            dribbling = 71, defending = 73, physical = 74, stamina = 83, marketValue = 5_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Samuel Julies", position = PlayerPosition.CM,
            jerseyNumber = 10, age = 34, overall = 74, pace = 72, shooting = 73, passing = 76,
            dribbling = 75, defending = 66, physical = 74, stamina = 79, marketValue = 4_500_000L,
            weeklyWage = 38_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Nhlanhla Chabalala", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 27, overall = 73, pace = 73, shooting = 61, passing = 73,
            dribbling = 71, defending = 75, physical = 78, stamina = 83, marketValue = 5_500_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Singnkhi Mpedi", position = PlayerPosition.CAM,
            jerseyNumber = 8, age = 24, overall = 73, pace = 81, shooting = 71, passing = 74,
            dribbling = 77, defending = 50, physical = 69, stamina = 83, marketValue = 5_500_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Thabang Sibanyoni", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 30, overall = 75, pace = 79, shooting = 78, passing = 69,
            dribbling = 73, defending = 48, physical = 83, stamina = 81, marketValue = 7_000_000L,
            weeklyWage = 42_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Matome Kekana", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 26, overall = 74, pace = 84, shooting = 72, passing = 72,
            dribbling = 78, defending = 48, physical = 70, stamina = 83, marketValue = 6_500_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Delano Abrahams", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 25, overall = 73, pace = 83, shooting = 72, passing = 70,
            dribbling = 76, defending = 46, physical = 70, stamina = 82, marketValue = 5_500_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Sipho Chaine Jr", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 24, overall = 71, pace = 57, shooting = 19, passing = 65,
            dribbling = 46, defending = 72, physical = 73, stamina = 79, marketValue = 3_500_000L,
            weeklyWage = 25_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Tebogo Mohlamonyane", position = PlayerPosition.LB,
            jerseyNumber = 14, age = 29, overall = 72, pace = 77, shooting = 50, passing = 69,
            dribbling = 69, defending = 72, physical = 73, stamina = 80, marketValue = 4_000_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Luvuyo Phewa", position = PlayerPosition.CAM,
            jerseyNumber = 15, age = 26, overall = 74, pace = 82, shooting = 74, passing = 76,
            dribbling = 79, defending = 52, physical = 71, stamina = 83, marketValue = 7_000_000L,
            weeklyWage = 36_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Sibusiso Mabiliso", position = PlayerPosition.LB,
            jerseyNumber = 18, age = 27, overall = 73, pace = 81, shooting = 54, passing = 71,
            dribbling = 72, defending = 73, physical = 73, stamina = 82, marketValue = 5_000_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = false
        )
    )

    private fun generateDurbanCitySquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Darren Johnson", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 28, overall = 74, pace = 59, shooting = 22, passing = 69,
            dribbling = 52, defending = 75, physical = 75, stamina = 81, marketValue = 5_500_000L,
            weeklyWage = 36_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Taariq Fielies", position = PlayerPosition.CB,
            jerseyNumber = 3, age = 33, overall = 75, pace = 68, shooting = 48, passing = 72,
            dribbling = 66, defending = 76, physical = 82, stamina = 80, marketValue = 6_000_000L,
            weeklyWage = 45_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Keanu Cupido", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 28, overall = 74, pace = 72, shooting = 46, passing = 71,
            dribbling = 65, defending = 75, physical = 79, stamina = 82, marketValue = 6_000_000L,
            weeklyWage = 38_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Kgotso Moleko", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 36, overall = 73, pace = 75, shooting = 52, passing = 70,
            dribbling = 70, defending = 74, physical = 76, stamina = 78, marketValue = 3_500_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Tercious Malepe", position = PlayerPosition.LB,
            jerseyNumber = 5, age = 29, overall = 74, pace = 78, shooting = 58, passing = 73,
            dribbling = 73, defending = 75, physical = 76, stamina = 82, marketValue = 6_000_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Lefa Firestone", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 27, overall = 73, pace = 73, shooting = 62, passing = 73,
            dribbling = 72, defending = 75, physical = 78, stamina = 82, marketValue = 5_000_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Wayde Jooste", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 33, overall = 74, pace = 82, shooting = 72, passing = 75,
            dribbling = 76, defending = 62, physical = 74, stamina = 81, marketValue = 5_500_000L,
            weeklyWage = 42_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Menzi Ndwandwe", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 28, overall = 74, pace = 80, shooting = 74, passing = 75,
            dribbling = 77, defending = 52, physical = 71, stamina = 82, marketValue = 6_000_000L,
            weeklyWage = 36_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Joslin Kamatuka", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 34, nationality = "Namibia", overall = 74, pace = 83, shooting = 73, passing = 72,
            dribbling = 77, defending = 50, physical = 72, stamina = 80, marketValue = 4_500_000L,
            weeklyWage = 38_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Siphelele Mthembu", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 38, overall = 74, pace = 68, shooting = 76, passing = 69,
            dribbling = 71, defending = 48, physical = 85, stamina = 75, marketValue = 3_000_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Bafana Kali", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 26, overall = 73, pace = 74, shooting = 69, passing = 74,
            dribbling = 74, defending = 70, physical = 73, stamina = 82, marketValue = 5_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Jean-Noel Amonome", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 28, nationality = "Gabon", overall = 73, pace = 58, shooting = 20, passing = 66,
            dribbling = 48, defending = 74, physical = 75, stamina = 79, marketValue = 4_500_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Abubakar Mobara", position = PlayerPosition.CB,
            jerseyNumber = 14, age = 32, overall = 74, pace = 72, shooting = 56, passing = 74,
            dribbling = 71, defending = 75, physical = 78, stamina = 80, marketValue = 5_500_000L,
            weeklyWage = 42_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Siphesihle Mkhize", position = PlayerPosition.CDM,
            jerseyNumber = 15, age = 26, overall = 72, pace = 72, shooting = 60, passing = 72,
            dribbling = 71, defending = 74, physical = 76, stamina = 82, marketValue = 4_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Prince Nxumalo", position = PlayerPosition.ST,
            jerseyNumber = 19, age = 35, overall = 73, pace = 74, shooting = 75, passing = 66,
            dribbling = 71, defending = 45, physical = 79, stamina = 77, marketValue = 3_500_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 1, isStartingEleven = false
        )
    )

    private fun generateJDRStarsSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Marcel Engelhardt", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 33, nationality = "Germany", overall = 73, pace = 56, shooting = 20, passing = 67,
            dribbling = 48, defending = 74, physical = 77, stamina = 79, marketValue = 4_500_000L,
            weeklyWage = 34_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Abel Mabaso", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 34, overall = 74, pace = 76, shooting = 58, passing = 73,
            dribbling = 73, defending = 75, physical = 76, stamina = 80, marketValue = 4_500_000L,
            weeklyWage = 38_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Phumlani Ntshangase", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 31, overall = 74, pace = 69, shooting = 52, passing = 72,
            dribbling = 68, defending = 75, physical = 80, stamina = 81, marketValue = 5_000_000L,
            weeklyWage = 38_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Boitumelo Pheko", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 27, overall = 72, pace = 71, shooting = 44, passing = 68,
            dribbling = 63, defending = 73, physical = 78, stamina = 81, marketValue = 4_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Sipho Sibiya", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 26, overall = 72, pace = 80, shooting = 50, passing = 69,
            dribbling = 70, defending = 72, physical = 73, stamina = 82, marketValue = 4_500_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Kgomotso Mosadi", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 26, overall = 74, pace = 86, shooting = 73, passing = 72,
            dribbling = 79, defending = 48, physical = 69, stamina = 83, marketValue = 6_500_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Vusi Mkhwanazi", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 28, overall = 73, pace = 72, shooting = 60, passing = 73,
            dribbling = 71, defending = 74, physical = 78, stamina = 82, marketValue = 5_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Nkosingiphile Mtambo", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 25, overall = 72, pace = 74, shooting = 68, passing = 74,
            dribbling = 73, defending = 69, physical = 72, stamina = 82, marketValue = 4_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Tebogo Reed", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 29, overall = 74, pace = 80, shooting = 76, passing = 68,
            dribbling = 74, defending = 46, physical = 79, stamina = 81, marketValue = 6_000_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Ishmael Wadi", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 31, nationality = "Zimbabwe", overall = 75, pace = 84, shooting = 76, passing = 72,
            dribbling = 78, defending = 48, physical = 74, stamina = 82, marketValue = 7_000_000L,
            weeklyWage = 40_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Moeketsi Makhanya", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 27, overall = 73, pace = 78, shooting = 72, passing = 75,
            dribbling = 76, defending = 50, physical = 70, stamina = 82, marketValue = 5_500_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Sipho Jembula", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 26, overall = 71, pace = 57, shooting = 19, passing = 65,
            dribbling = 46, defending = 72, physical = 73, stamina = 78, marketValue = 3_000_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Elasto Kapowezha Jr", position = PlayerPosition.CM,
            jerseyNumber = 14, age = 24, overall = 71, pace = 73, shooting = 66, passing = 72,
            dribbling = 72, defending = 67, physical = 71, stamina = 81, marketValue = 3_800_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Tshepo Mashigo", position = PlayerPosition.RW,
            jerseyNumber = 17, age = 25, overall = 72, pace = 83, shooting = 70, passing = 69,
            dribbling = 75, defending = 44, physical = 68, stamina = 81, marketValue = 4_500_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Malebogo Modise", position = PlayerPosition.LB,
            jerseyNumber = 19, age = 26, overall = 73, pace = 82, shooting = 55, passing = 72,
            dribbling = 73, defending = 72, physical = 73, stamina = 83, marketValue = 5_500_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = false
        )
    )

    private fun generateCasricStarsSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Ludwe Mngxashe", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 28, overall = 72, pace = 57, shooting = 20, passing = 66,
            dribbling = 48, defending = 73, physical = 74, stamina = 79, marketValue = 4_000_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Ngoanamello Rammala", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 26, overall = 72, pace = 80, shooting = 50, passing = 69,
            dribbling = 71, defending = 72, physical = 73, stamina = 82, marketValue = 4_200_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Keletso Sifama", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 23, overall = 73, pace = 73, shooting = 48, passing = 69,
            dribbling = 65, defending = 74, physical = 78, stamina = 82, marketValue = 5_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Mumuni Abubakar", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 32, nationality = "Ghana", overall = 73, pace = 67, shooting = 52, passing = 72,
            dribbling = 66, defending = 74, physical = 80, stamina = 80, marketValue = 4_000_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Sipho Mngomezulu", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 25, overall = 72, pace = 80, shooting = 51, passing = 68,
            dribbling = 70, defending = 72, physical = 72, stamina = 82, marketValue = 4_000_000L,
            weeklyWage = 25_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Thabang Rakwena", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 27, overall = 72, pace = 72, shooting = 60, passing = 72,
            dribbling = 70, defending = 73, physical = 77, stamina = 82, marketValue = 4_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Kgomotso Mosadi Jr", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 24, overall = 73, pace = 85, shooting = 72, passing = 70,
            dribbling = 77, defending = 46, physical = 68, stamina = 83, marketValue = 5_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Given Thibedi", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 28, overall = 74, pace = 75, shooting = 70, passing = 77,
            dribbling = 78, defending = 66, physical = 71, stamina = 82, marketValue = 6_000_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Decious Sikhosana", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 29, overall = 73, pace = 79, shooting = 75, passing = 66,
            dribbling = 72, defending = 45, physical = 80, stamina = 80, marketValue = 5_000_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Mfundo Thikazi", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 25, overall = 74, pace = 85, shooting = 74, passing = 72,
            dribbling = 80, defending = 48, physical = 69, stamina = 83, marketValue = 6_500_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Siphiwe Mahlangu", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 27, overall = 72, pace = 78, shooting = 71, passing = 74,
            dribbling = 75, defending = 48, physical = 69, stamina = 81, marketValue = 4_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Thabiso Mashishi", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 25, overall = 70, pace = 56, shooting = 18, passing = 64,
            dribbling = 45, defending = 71, physical = 72, stamina = 78, marketValue = 2_800_000L,
            weeklyWage = 20_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Katlego Cwinyane", position = PlayerPosition.CM,
            jerseyNumber = 14, age = 26, overall = 71, pace = 72, shooting = 65, passing = 72,
            dribbling = 71, defending = 67, physical = 71, stamina = 80, marketValue = 3_500_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Realeboga Mofokeng", position = PlayerPosition.ST,
            jerseyNumber = 17, age = 23, overall = 72, pace = 81, shooting = 73, passing = 64,
            dribbling = 73, defending = 43, physical = 76, stamina = 82, marketValue = 4_500_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 3, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Zwelakhe Mkhize", position = PlayerPosition.RB,
            jerseyNumber = 18, age = 25, overall = 71, pace = 79, shooting = 49, passing = 68,
            dribbling = 69, defending = 71, physical = 72, stamina = 81, marketValue = 3_500_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = false
        )
    )

    private fun generateHungryLionsSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Bani Dlamini", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 27, overall = 72, pace = 57, shooting = 20, passing = 66,
            dribbling = 48, defending = 73, physical = 74, stamina = 80, marketValue = 4_000_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Morena Jacobs", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 27, overall = 72, pace = 80, shooting = 51, passing = 69,
            dribbling = 71, defending = 72, physical = 73, stamina = 82, marketValue = 4_000_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Sodiq Suraj", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 32, nationality = "Nigeria", overall = 73, pace = 68, shooting = 46, passing = 69,
            dribbling = 64, defending = 74, physical = 81, stamina = 80, marketValue = 4_500_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Banele Hlophe", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 25, overall = 72, pace = 71, shooting = 44, passing = 68,
            dribbling = 63, defending = 73, physical = 78, stamina = 81, marketValue = 4_000_000L,
            weeklyWage = 25_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Boikanyo Komane", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 33, overall = 72, pace = 76, shooting = 54, passing = 70,
            dribbling = 70, defending = 73, physical = 75, stamina = 79, marketValue = 3_500_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Tshepo Kakora", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 26, overall = 72, pace = 73, shooting = 61, passing = 72,
            dribbling = 71, defending = 74, physical = 77, stamina = 83, marketValue = 4_500_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Stanley Muishond", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 28, overall = 73, pace = 79, shooting = 73, passing = 75,
            dribbling = 77, defending = 50, physical = 70, stamina = 82, marketValue = 5_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Ronaldo Van Wyk", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 25, overall = 73, pace = 85, shooting = 73, passing = 71,
            dribbling = 78, defending = 46, physical = 69, stamina = 83, marketValue = 5_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Mzwandile Buthelezi", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 26, overall = 73, pace = 80, shooting = 75, passing = 67,
            dribbling = 73, defending = 45, physical = 79, stamina = 81, marketValue = 5_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Edmore Chirambadare", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 34, nationality = "Zimbabwe", overall = 73, pace = 79, shooting = 74, passing = 72,
            dribbling = 76, defending = 48, physical = 73, stamina = 79, marketValue = 4_000_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Raymond Daniels", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 27, overall = 72, pace = 74, shooting = 68, passing = 73,
            dribbling = 73, defending = 69, physical = 72, stamina = 81, marketValue = 4_200_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Kemorena Seitlheko", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 24, overall = 70, pace = 56, shooting = 18, passing = 63,
            dribbling = 45, defending = 71, physical = 72, stamina = 78, marketValue = 2_800_000L,
            weeklyWage = 20_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Vuyisile Wana", position = PlayerPosition.RW,
            jerseyNumber = 14, age = 37, overall = 71, pace = 75, shooting = 70, passing = 70,
            dribbling = 73, defending = 46, physical = 68, stamina = 75, marketValue = 2_200_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Thato Mohlamme", position = PlayerPosition.CAM,
            jerseyNumber = 15, age = 26, overall = 72, pace = 78, shooting = 70, passing = 74,
            dribbling = 75, defending = 48, physical = 69, stamina = 81, marketValue = 4_000_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Khomotso Marebane", position = PlayerPosition.ST,
            jerseyNumber = 18, age = 24, overall = 72, pace = 81, shooting = 73, passing = 65,
            dribbling = 73, defending = 43, physical = 77, stamina = 82, marketValue = 4_200_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 3, isStartingEleven = false
        )
    )

    private fun generateUpingtonCitySquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Mbambo Sithole", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 28, overall = 72, pace = 58, shooting = 20, passing = 66,
            dribbling = 48, defending = 73, physical = 74, stamina = 80, marketValue = 4_000_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Sipho Maluleke", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 25, overall = 72, pace = 81, shooting = 50, passing = 69,
            dribbling = 71, defending = 72, physical = 73, stamina = 83, marketValue = 4_500_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Keletso Makgalwa", position = PlayerPosition.RW,
            jerseyNumber = 10, age = 29, overall = 75, pace = 86, shooting = 76, passing = 75,
            dribbling = 82, defending = 50, physical = 71, stamina = 84, marketValue = 8_500_000L,
            weeklyWage = 48_000L, contractYearsRemaining = 2, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Zuko Mdunyelwa Jr", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 24, overall = 72, pace = 71, shooting = 44, passing = 68,
            dribbling = 63, defending = 73, physical = 78, stamina = 82, marketValue = 4_200_000L,
            weeklyWage = 25_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Mthokozisi Dube Jr", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 27, overall = 72, pace = 70, shooting = 45, passing = 69,
            dribbling = 64, defending = 74, physical = 79, stamina = 81, marketValue = 4_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Bevan Fransman Jr", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 26, overall = 71, pace = 79, shooting = 52, passing = 68,
            dribbling = 70, defending = 72, physical = 73, stamina = 82, marketValue = 3_800_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Carl Lark", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 30, overall = 74, pace = 80, shooting = 76, passing = 68,
            dribbling = 73, defending = 46, physical = 81, stamina = 81, marketValue = 6_000_000L,
            weeklyWage = 36_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Trevor Mokwena", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 27, overall = 72, pace = 72, shooting = 60, passing = 72,
            dribbling = 70, defending = 73, physical = 77, stamina = 82, marketValue = 4_200_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Warrick Gelant", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 25, overall = 73, pace = 84, shooting = 73, passing = 71,
            dribbling = 77, defending = 46, physical = 69, stamina = 82, marketValue = 5_000_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Reece Fredericks", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 26, overall = 72, pace = 74, shooting = 68, passing = 73,
            dribbling = 73, defending = 69, physical = 72, stamina = 82, marketValue = 4_200_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Gershin Kock", position = PlayerPosition.CAM,
            jerseyNumber = 7, age = 24, overall = 72, pace = 80, shooting = 71, passing = 73,
            dribbling = 76, defending = 48, physical = 68, stamina = 82, marketValue = 4_500_000L,
            weeklyWage = 25_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Gideon Louw", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 23, overall = 69, pace = 56, shooting = 18, passing = 63,
            dribbling = 44, defending = 70, physical = 72, stamina = 78, marketValue = 2_500_000L,
            weeklyWage = 18_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Shane Williams", position = PlayerPosition.CM,
            jerseyNumber = 14, age = 27, overall = 71, pace = 72, shooting = 65, passing = 72,
            dribbling = 71, defending = 67, physical = 71, stamina = 80, marketValue = 3_500_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Bradley Grobler Jr", position = PlayerPosition.ST,
            jerseyNumber = 17, age = 23, overall = 72, pace = 79, shooting = 74, passing = 65,
            dribbling = 72, defending = 44, physical = 77, stamina = 81, marketValue = 4_200_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 3, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Curran Van Der Merwe", position = PlayerPosition.CB,
            jerseyNumber = 18, age = 25, overall = 71, pace = 69, shooting = 42, passing = 66,
            dribbling = 61, defending = 72, physical = 77, stamina = 80, marketValue = 3_500_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = false
        )
    )

    private fun generateOrbitCollegeSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Luyanda Gwala", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 26, overall = 72, pace = 57, shooting = 20, passing = 66,
            dribbling = 48, defending = 73, physical = 74, stamina = 80, marketValue = 4_000_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Kagiso Mokoena", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 24, overall = 72, pace = 82, shooting = 50, passing = 69,
            dribbling = 71, defending = 72, physical = 73, stamina = 83, marketValue = 4_200_000L,
            weeklyWage = 25_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Gopolang Khuto", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 29, overall = 73, pace = 70, shooting = 45, passing = 69,
            dribbling = 63, defending = 74, physical = 80, stamina = 81, marketValue = 4_800_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Thabang Ndlovu", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 25, overall = 72, pace = 71, shooting = 43, passing = 67,
            dribbling = 62, defending = 73, physical = 78, stamina = 81, marketValue = 4_000_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Sibusiso Sithole", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 25, overall = 72, pace = 80, shooting = 51, passing = 69,
            dribbling = 70, defending = 72, physical = 73, stamina = 82, marketValue = 4_000_000L,
            weeklyWage = 25_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Mbulelo Wagaba", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 28, overall = 73, pace = 73, shooting = 62, passing = 73,
            dribbling = 71, defending = 74, physical = 78, stamina = 83, marketValue = 5_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Tshepo Mashigo Jr", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 25, overall = 73, pace = 80, shooting = 73, passing = 75,
            dribbling = 77, defending = 50, physical = 69, stamina = 82, marketValue = 5_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Aupa Moeketsi", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 24, overall = 73, pace = 86, shooting = 72, passing = 70,
            dribbling = 78, defending = 46, physical = 68, stamina = 83, marketValue = 5_500_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Thabiso Brown Jr", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 27, overall = 73, pace = 80, shooting = 76, passing = 67,
            dribbling = 73, defending = 45, physical = 79, stamina = 81, marketValue = 5_200_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Thato Mohlamme Jr", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 26, overall = 73, pace = 83, shooting = 73, passing = 71,
            dribbling = 76, defending = 48, physical = 71, stamina = 82, marketValue = 5_000_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Kgotso Mofokeng", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 26, overall = 72, pace = 74, shooting = 68, passing = 73,
            dribbling = 73, defending = 69, physical = 72, stamina = 82, marketValue = 4_200_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Dumisani Khumalo", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 23, overall = 70, pace = 56, shooting = 18, passing = 63,
            dribbling = 44, defending = 71, physical = 72, stamina = 78, marketValue = 2_800_000L,
            weeklyWage = 18_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Luyanda Nkosi", position = PlayerPosition.CB,
            jerseyNumber = 14, age = 26, overall = 71, pace = 68, shooting = 42, passing = 66,
            dribbling = 60, defending = 72, physical = 76, stamina = 80, marketValue = 3_500_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Mpho Maluleke", position = PlayerPosition.CM,
            jerseyNumber = 15, age = 24, overall = 71, pace = 73, shooting = 65, passing = 71,
            dribbling = 71, defending = 67, physical = 71, stamina = 80, marketValue = 3_600_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Sphiwe Dube", position = PlayerPosition.ST,
            jerseyNumber = 17, age = 24, overall = 72, pace = 81, shooting = 73, passing = 64,
            dribbling = 72, defending = 43, physical = 76, stamina = 81, marketValue = 4_200_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 3, isStartingEleven = false
        )
    )

    private fun generateVendaFCSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Abduraman Sangare", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 29, nationality = "Ivory Coast", overall = 73, pace = 58, shooting = 22, passing = 68,
            dribbling = 50, defending = 74, physical = 76, stamina = 81, marketValue = 5_000_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Kgothatso Mariba", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 26, overall = 72, pace = 80, shooting = 50, passing = 69,
            dribbling = 71, defending = 72, physical = 73, stamina = 82, marketValue = 4_200_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Nicholas Lukhubeni", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 30, overall = 74, pace = 79, shooting = 58, passing = 72,
            dribbling = 73, defending = 74, physical = 76, stamina = 83, marketValue = 6_000_000L,
            weeklyWage = 38_000L, contractYearsRemaining = 2, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Matome Mabeba", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 34, overall = 73, pace = 75, shooting = 68, passing = 74,
            dribbling = 72, defending = 72, physical = 74, stamina = 79, marketValue = 3_800_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Sihle Ndlovu", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 28, overall = 72, pace = 70, shooting = 44, passing = 68,
            dribbling = 63, defending = 73, physical = 79, stamina = 81, marketValue = 4_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Nhlanhla Makhubela", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 28, overall = 73, pace = 72, shooting = 61, passing = 73,
            dribbling = 71, defending = 74, physical = 78, stamina = 82, marketValue = 5_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Tatenda Tavengwa", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 29, nationality = "Zimbabwe", overall = 73, pace = 74, shooting = 67, passing = 74,
            dribbling = 73, defending = 71, physical = 75, stamina = 83, marketValue = 5_000_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Moeketsi Sekola", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 36, overall = 74, pace = 74, shooting = 77, passing = 69,
            dribbling = 72, defending = 46, physical = 82, stamina = 77, marketValue = 3_500_000L,
            weeklyWage = 36_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Thilivhali Mulaudzi", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 25, overall = 73, pace = 84, shooting = 72, passing = 70,
            dribbling = 77, defending = 46, physical = 68, stamina = 82, marketValue = 5_200_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Edmore Chirambadare Jr", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 27, overall = 73, pace = 82, shooting = 73, passing = 71,
            dribbling = 76, defending = 48, physical = 72, stamina = 81, marketValue = 5_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Rudzani Thobo", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 26, overall = 72, pace = 78, shooting = 71, passing = 74,
            dribbling = 75, defending = 49, physical = 69, stamina = 81, marketValue = 4_500_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Harold Ndlovu", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 34, overall = 71, pace = 56, shooting = 18, passing = 64,
            dribbling = 46, defending = 72, physical = 74, stamina = 77, marketValue = 2_800_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Kgomotso Mosadi III", position = PlayerPosition.RW,
            jerseyNumber = 14, age = 24, overall = 71, pace = 83, shooting = 69, passing = 68,
            dribbling = 74, defending = 44, physical = 67, stamina = 80, marketValue = 3_800_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Siphosethu Meveni", position = PlayerPosition.CM,
            jerseyNumber = 15, age = 25, overall = 71, pace = 72, shooting = 65, passing = 71,
            dribbling = 71, defending = 67, physical = 71, stamina = 80, marketValue = 3_600_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Bonginkosi Makume Jr", position = PlayerPosition.CB,
            jerseyNumber = 18, age = 25, overall = 71, pace = 68, shooting = 42, passing = 65,
            dribbling = 60, defending = 72, physical = 76, stamina = 80, marketValue = 3_500_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = false
        )
    )

    private fun generatePretoriaCalliesSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Itumeleng Lesu", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 28, overall = 72, pace = 57, shooting = 20, passing = 66,
            dribbling = 48, defending = 73, physical = 74, stamina = 80, marketValue = 4_000_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Edward Manqele", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 38, overall = 73, pace = 70, shooting = 76, passing = 68,
            dribbling = 72, defending = 46, physical = 82, stamina = 75, marketValue = 2_800_000L,
            weeklyWage = 36_000L, contractYearsRemaining = 1, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Siphelele Mthembu Jr", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 28, overall = 72, pace = 70, shooting = 44, passing = 68,
            dribbling = 63, defending = 73, physical = 79, stamina = 81, marketValue = 4_200_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Kgomotso Koena", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 26, overall = 72, pace = 80, shooting = 50, passing = 69,
            dribbling = 71, defending = 72, physical = 73, stamina = 82, marketValue = 4_200_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Thabiso Lebitso Jr", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 25, overall = 72, pace = 81, shooting = 52, passing = 70,
            dribbling = 71, defending = 72, physical = 72, stamina = 83, marketValue = 4_200_000L,
            weeklyWage = 25_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Wandisile Letlabika", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 36, overall = 73, pace = 66, shooting = 48, passing = 70,
            dribbling = 64, defending = 74, physical = 80, stamina = 77, marketValue = 3_000_000L,
            weeklyWage = 35_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Pule Maraisane", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 30, overall = 74, pace = 81, shooting = 74, passing = 76,
            dribbling = 80, defending = 50, physical = 69, stamina = 81, marketValue = 6_500_000L,
            weeklyWage = 38_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Mlungisi Mbunjana Jr", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 27, overall = 72, pace = 72, shooting = 60, passing = 72,
            dribbling = 70, defending = 73, physical = 77, stamina = 82, marketValue = 4_200_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Siphelele Luthuli", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 30, overall = 73, pace = 74, shooting = 70, passing = 75,
            dribbling = 75, defending = 67, physical = 72, stamina = 81, marketValue = 5_000_000L,
            weeklyWage = 32_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Kefuwe Sesele", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 25, overall = 72, pace = 84, shooting = 71, passing = 70,
            dribbling = 76, defending = 46, physical = 68, stamina = 82, marketValue = 4_500_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Gregory Damons", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 29, overall = 72, pace = 81, shooting = 72, passing = 70,
            dribbling = 75, defending = 48, physical = 71, stamina = 81, marketValue = 4_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Sibusiso Sithole Jr", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 24, overall = 70, pace = 56, shooting = 18, passing = 63,
            dribbling = 44, defending = 71, physical = 72, stamina = 78, marketValue = 2_800_000L,
            weeklyWage = 20_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Thabiso Nkoana", position = PlayerPosition.ST,
            jerseyNumber = 17, age = 33, overall = 72, pace = 76, shooting = 73, passing = 66,
            dribbling = 71, defending = 45, physical = 77, stamina = 78, marketValue = 3_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 1, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Lesego Sebetlela", position = PlayerPosition.CM,
            jerseyNumber = 14, age = 25, overall = 71, pace = 72, shooting = 65, passing = 71,
            dribbling = 71, defending = 67, physical = 71, stamina = 80, marketValue = 3_500_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Kgotso Malope", position = PlayerPosition.CAM,
            jerseyNumber = 15, age = 31, overall = 72, pace = 77, shooting = 70, passing = 74,
            dribbling = 76, defending = 48, physical = 68, stamina = 79, marketValue = 3_800_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 1, isStartingEleven = false
        )
    )

    private fun generateMilfordSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Sipho Khuzwayo", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 27, overall = 72, pace = 58, shooting = 20, passing = 66,
            dribbling = 48, defending = 73, physical = 74, stamina = 80, marketValue = 4_000_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Bheki Mkhize", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 26, overall = 71, pace = 80, shooting = 50, passing = 68,
            dribbling = 70, defending = 72, physical = 73, stamina = 82, marketValue = 3_800_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Sandile Zungu", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 29, overall = 73, pace = 69, shooting = 45, passing = 69,
            dribbling = 63, defending = 74, physical = 80, stamina = 81, marketValue = 4_800_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Thulani Gumede", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 25, overall = 72, pace = 70, shooting = 43, passing = 67,
            dribbling = 62, defending = 73, physical = 78, stamina = 81, marketValue = 4_000_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Nkosikhona Ndlovu", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 25, overall = 71, pace = 79, shooting = 51, passing = 68,
            dribbling = 70, defending = 71, physical = 72, stamina = 82, marketValue = 3_800_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Mthokozisi Cele Jr", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 28, overall = 72, pace = 72, shooting = 61, passing = 72,
            dribbling = 70, defending = 73, physical = 77, stamina = 82, marketValue = 4_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Sipho Mthembu", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 26, overall = 72, pace = 73, shooting = 67, passing = 73,
            dribbling = 73, defending = 69, physical = 72, stamina = 82, marketValue = 4_200_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Lindokuhle Mtshali Jr", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 26, overall = 73, pace = 80, shooting = 73, passing = 75,
            dribbling = 78, defending = 49, physical = 69, stamina = 82, marketValue = 5_500_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Sthembiso Ngcobo Jr", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 28, overall = 73, pace = 79, shooting = 75, passing = 67,
            dribbling = 72, defending = 45, physical = 80, stamina = 80, marketValue = 5_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Sanele Zuma", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 24, overall = 72, pace = 84, shooting = 71, passing = 69,
            dribbling = 76, defending = 45, physical = 68, stamina = 82, marketValue = 4_500_000L,
            weeklyWage = 25_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Nkosinathi Sibeko", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 25, overall = 72, pace = 82, shooting = 72, passing = 70,
            dribbling = 75, defending = 46, physical = 70, stamina = 82, marketValue = 4_500_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Lucky Mhlongo", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 23, overall = 70, pace = 56, shooting = 18, passing = 63,
            dribbling = 44, defending = 71, physical = 72, stamina = 78, marketValue = 2_800_000L,
            weeklyWage = 18_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Mandla Dlamini", position = PlayerPosition.CB,
            jerseyNumber = 14, age = 25, overall = 71, pace = 68, shooting = 42, passing = 65,
            dribbling = 60, defending = 72, physical = 76, stamina = 80, marketValue = 3_500_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Siyabonga Shandu", position = PlayerPosition.CM,
            jerseyNumber = 15, age = 24, overall = 71, pace = 72, shooting = 65, passing = 71,
            dribbling = 71, defending = 67, physical = 70, stamina = 80, marketValue = 3_500_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Menziwa Ntuli", position = PlayerPosition.ST,
            jerseyNumber = 17, age = 24, overall = 71, pace = 80, shooting = 72, passing = 64,
            dribbling = 72, defending = 43, physical = 75, stamina = 81, marketValue = 4_000_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 3, isStartingEleven = false
        )
    )

    private fun generateHighburySquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Sinethemba Mngxande", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 27, overall = 71, pace = 57, shooting = 19, passing = 65,
            dribbling = 47, defending = 72, physical = 74, stamina = 79, marketValue = 3_500_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Luyolo Nomandela Jr", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 26, overall = 72, pace = 84, shooting = 72, passing = 71,
            dribbling = 77, defending = 46, physical = 68, stamina = 82, marketValue = 4_500_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Zwelakhe Mkhize Jr", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 28, overall = 72, pace = 69, shooting = 44, passing = 68,
            dribbling = 63, defending = 73, physical = 79, stamina = 81, marketValue = 4_000_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Siyanda Xulu Jr", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 25, overall = 71, pace = 70, shooting = 42, passing = 66,
            dribbling = 61, defending = 72, physical = 77, stamina = 80, marketValue = 3_800_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Mzwanele Mahashe Jr", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 25, overall = 71, pace = 79, shooting = 49, passing = 68,
            dribbling = 69, defending = 71, physical = 72, stamina = 81, marketValue = 3_500_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Thabiso Mokoena Jr", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 24, overall = 71, pace = 80, shooting = 50, passing = 68,
            dribbling = 70, defending = 71, physical = 72, stamina = 82, marketValue = 3_600_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Buyani Sali", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 30, overall = 72, pace = 71, shooting = 60, passing = 72,
            dribbling = 70, defending = 73, physical = 77, stamina = 81, marketValue = 4_200_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 1, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Sonwabile Mfecane", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 25, overall = 71, pace = 73, shooting = 66, passing = 72,
            dribbling = 72, defending = 68, physical = 71, stamina = 81, marketValue = 3_800_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Phakamani Mahlambi Jr", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 27, overall = 73, pace = 82, shooting = 73, passing = 75,
            dribbling = 78, defending = 48, physical = 69, stamina = 81, marketValue = 5_000_000L,
            weeklyWage = 30_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Mxolisi Kunene Jr", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 26, overall = 72, pace = 83, shooting = 71, passing = 70,
            dribbling = 76, defending = 46, physical = 70, stamina = 82, marketValue = 4_200_000L,
            weeklyWage = 25_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Bonginkosi Ntuli Jr", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 27, overall = 72, pace = 78, shooting = 74, passing = 66,
            dribbling = 71, defending = 44, physical = 80, stamina = 80, marketValue = 4_500_000L,
            weeklyWage = 28_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Thabiso Mphephu", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 23, overall = 69, pace = 55, shooting = 18, passing = 62,
            dribbling = 44, defending = 70, physical = 71, stamina = 78, marketValue = 2_400_000L,
            weeklyWage = 18_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Ntlantla Mqaba", position = PlayerPosition.CB,
            jerseyNumber = 14, age = 24, overall = 70, pace = 68, shooting = 41, passing = 65,
            dribbling = 59, defending = 71, physical = 75, stamina = 79, marketValue = 3_000_000L,
            weeklyWage = 20_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Siphelele Zungu", position = PlayerPosition.CM,
            jerseyNumber = 15, age = 23, overall = 70, pace = 72, shooting = 64, passing = 70,
            dribbling = 70, defending = 66, physical = 70, stamina = 80, marketValue = 3_000_000L,
            weeklyWage = 20_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Sinethemba Jantjie Jr", position = PlayerPosition.ST,
            jerseyNumber = 17, age = 24, overall = 71, pace = 80, shooting = 72, passing = 64,
            dribbling = 72, defending = 43, physical = 75, stamina = 81, marketValue = 3_800_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 3, isStartingEleven = false
        )
    )

    private fun generateKrugerUnitedSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Mvelo Sithole", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 26, overall = 71, pace = 57, shooting = 19, passing = 65,
            dribbling = 47, defending = 72, physical = 74, stamina = 79, marketValue = 3_500_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Thabani Mabaso", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 25, overall = 71, pace = 80, shooting = 49, passing = 68,
            dribbling = 70, defending = 71, physical = 72, stamina = 82, marketValue = 3_500_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Vusumuzi Zulu Jr", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 28, overall = 72, pace = 69, shooting = 44, passing = 68,
            dribbling = 63, defending = 73, physical = 79, stamina = 81, marketValue = 4_000_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Mandla Ndlovu", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 24, overall = 71, pace = 70, shooting = 42, passing = 66,
            dribbling = 61, defending = 72, physical = 77, stamina = 80, marketValue = 3_800_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Bongani Cele", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 25, overall = 71, pace = 79, shooting = 50, passing = 68,
            dribbling = 70, defending = 71, physical = 72, stamina = 81, marketValue = 3_500_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Nhlanhla Gumede", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 27, overall = 72, pace = 72, shooting = 60, passing = 72,
            dribbling = 70, defending = 73, physical = 77, stamina = 82, marketValue = 4_000_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Kagiso Mthethwa", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 25, overall = 71, pace = 73, shooting = 66, passing = 72,
            dribbling = 72, defending = 68, physical = 71, stamina = 81, marketValue = 3_800_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Lungelo Radebe", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 26, overall = 72, pace = 79, shooting = 72, passing = 74,
            dribbling = 76, defending = 49, physical = 68, stamina = 81, marketValue = 4_500_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Sibusiso Shandu Jr", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 24, overall = 72, pace = 84, shooting = 71, passing = 69,
            dribbling = 76, defending = 45, physical = 68, stamina = 82, marketValue = 4_200_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Dumisani Hadebe Jr", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 27, overall = 72, pace = 78, shooting = 74, passing = 66,
            dribbling = 71, defending = 44, physical = 80, stamina = 80, marketValue = 4_200_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Thabang Tau", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 25, overall = 72, pace = 83, shooting = 71, passing = 70,
            dribbling = 76, defending = 46, physical = 70, stamina = 82, marketValue = 4_200_000L,
            weeklyWage = 25_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Bafana Khumalo", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 23, overall = 69, pace = 55, shooting = 18, passing = 62,
            dribbling = 44, defending = 70, physical = 71, stamina = 78, marketValue = 2_400_000L,
            weeklyWage = 18_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Siphamandla Buthelezi", position = PlayerPosition.CB,
            jerseyNumber = 14, age = 24, overall = 70, pace = 68, shooting = 41, passing = 65,
            dribbling = 59, defending = 71, physical = 75, stamina = 79, marketValue = 3_000_000L,
            weeklyWage = 20_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Mlungisi Zungu Jr", position = PlayerPosition.CM,
            jerseyNumber = 15, age = 24, overall = 70, pace = 72, shooting = 64, passing = 70,
            dribbling = 70, defending = 66, physical = 70, stamina = 80, marketValue = 3_000_000L,
            weeklyWage = 20_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Katlego Mabena", position = PlayerPosition.ST,
            jerseyNumber = 17, age = 23, overall = 71, pace = 80, shooting = 72, passing = 64,
            dribbling = 72, defending = 43, physical = 75, stamina = 81, marketValue = 3_800_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 3, isStartingEleven = false
        )
    )

    private fun generateLerumaUnitedSquad(teamId: String): List<PlayerEntity> = listOf(
        PlayerEntity(
            id = "${teamId}_1", teamId = teamId, name = "Vusi Mashego", position = PlayerPosition.GK,
            jerseyNumber = 1, age = 26, overall = 71, pace = 57, shooting = 19, passing = 65,
            dribbling = 47, defending = 72, physical = 74, stamina = 79, marketValue = 3_500_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_2", teamId = teamId, name = "Themba Maluleke", position = PlayerPosition.RB,
            jerseyNumber = 2, age = 25, overall = 71, pace = 80, shooting = 49, passing = 68,
            dribbling = 70, defending = 71, physical = 72, stamina = 82, marketValue = 3_500_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_3", teamId = teamId, name = "Nkululeko Nkosi", position = PlayerPosition.CB,
            jerseyNumber = 4, age = 28, overall = 72, pace = 69, shooting = 44, passing = 68,
            dribbling = 63, defending = 73, physical = 79, stamina = 81, marketValue = 4_000_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isCaptain = true, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_4", teamId = teamId, name = "Jabulani Mthembu", position = PlayerPosition.CB,
            jerseyNumber = 5, age = 24, overall = 71, pace = 70, shooting = 42, passing = 66,
            dribbling = 61, defending = 72, physical = 77, stamina = 80, marketValue = 3_800_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_5", teamId = teamId, name = "Sfiso Mbatha", position = PlayerPosition.LB,
            jerseyNumber = 3, age = 25, overall = 71, pace = 79, shooting = 50, passing = 68,
            dribbling = 70, defending = 71, physical = 72, stamina = 81, marketValue = 3_500_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_6", teamId = teamId, name = "Kagiso Khoza", position = PlayerPosition.CDM,
            jerseyNumber = 6, age = 27, overall = 72, pace = 72, shooting = 60, passing = 72,
            dribbling = 70, defending = 73, physical = 77, stamina = 82, marketValue = 4_000_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_7", teamId = teamId, name = "Sibusiso Maseko", position = PlayerPosition.CM,
            jerseyNumber = 8, age = 25, overall = 71, pace = 73, shooting = 66, passing = 72,
            dribbling = 72, defending = 68, physical = 71, stamina = 81, marketValue = 3_800_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_8", teamId = teamId, name = "Ayanda Modise", position = PlayerPosition.CAM,
            jerseyNumber = 10, age = 26, overall = 72, pace = 79, shooting = 72, passing = 74,
            dribbling = 76, defending = 49, physical = 68, stamina = 81, marketValue = 4_500_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_9", teamId = teamId, name = "Katlego Mabaso Jr", position = PlayerPosition.RW,
            jerseyNumber = 7, age = 24, overall = 72, pace = 84, shooting = 71, passing = 69,
            dribbling = 76, defending = 45, physical = 68, stamina = 82, marketValue = 4_200_000L,
            weeklyWage = 24_000L, contractYearsRemaining = 3, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_10", teamId = teamId, name = "Tshepo Gwala", position = PlayerPosition.ST,
            jerseyNumber = 9, age = 27, overall = 72, pace = 78, shooting = 74, passing = 66,
            dribbling = 71, defending = 44, physical = 80, stamina = 80, marketValue = 4_200_000L,
            weeklyWage = 26_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_11", teamId = teamId, name = "Thabang Ntuli", position = PlayerPosition.LW,
            jerseyNumber = 11, age = 25, overall = 72, pace = 83, shooting = 71, passing = 70,
            dribbling = 76, defending = 46, physical = 70, stamina = 82, marketValue = 4_200_000L,
            weeklyWage = 25_000L, contractYearsRemaining = 2, isStartingEleven = true
        ),
        PlayerEntity(
            id = "${teamId}_12", teamId = teamId, name = "Lebohang Sithole", position = PlayerPosition.GK,
            jerseyNumber = 16, age = 23, overall = 69, pace = 55, shooting = 18, passing = 62,
            dribbling = 44, defending = 70, physical = 71, stamina = 78, marketValue = 2_400_000L,
            weeklyWage = 18_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_13", teamId = teamId, name = "Thokozani Shandu", position = PlayerPosition.CB,
            jerseyNumber = 14, age = 24, overall = 70, pace = 68, shooting = 41, passing = 65,
            dribbling = 59, defending = 71, physical = 75, stamina = 79, marketValue = 3_000_000L,
            weeklyWage = 20_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_14", teamId = teamId, name = "Nhlakanipho Khoza", position = PlayerPosition.CM,
            jerseyNumber = 15, age = 24, overall = 70, pace = 72, shooting = 64, passing = 70,
            dribbling = 70, defending = 66, physical = 70, stamina = 80, marketValue = 3_000_000L,
            weeklyWage = 20_000L, contractYearsRemaining = 2, isStartingEleven = false
        ),
        PlayerEntity(
            id = "${teamId}_15", teamId = teamId, name = "Sphiwe Radebe", position = PlayerPosition.ST,
            jerseyNumber = 17, age = 23, overall = 71, pace = 80, shooting = 72, passing = 64,
            dribbling = 72, defending = 43, physical = 75, stamina = 81, marketValue = 3_800_000L,
            weeklyWage = 22_000L, contractYearsRemaining = 3, isStartingEleven = false
        )
    )

    private fun generateGenericSquad(team: TeamEntity): List<PlayerEntity> {
        val baseOvr = team.ratingOverall
        val namesByPos = listOf(
            Triple(PlayerPosition.GK, 1, listOf("Bafana Mokoena", "Themba Khumalo")),
            Triple(PlayerPosition.RB, 2, listOf("Sipho Sithole", "Bongani Dlamini")),
            Triple(PlayerPosition.CB, 3, listOf("Mandla Nkosi", "Vusumuzi Zulu")),
            Triple(PlayerPosition.CB, 4, listOf("Nhlanhla Ndlovu", "Sifiso Gumede")),
            Triple(PlayerPosition.LB, 5, listOf("Mthokozisi Cele", "Thabo Mbatha")),
            Triple(PlayerPosition.CDM, 6, listOf("Nkululeko Mthembu", "Jabulani Shandu")),
            Triple(PlayerPosition.CM, 8, listOf("Kagiso Maluleke", "Bonginkosi Khoza")),
            Triple(PlayerPosition.CAM, 10, listOf("Sibusiso Radebe", "Lungelo Maseko")),
            Triple(PlayerPosition.RW, 7, listOf("Katlego Modise", "Ayanda Mabaso")),
            Triple(PlayerPosition.ST, 9, listOf("Tshepo Tau", "Dumisani Hadebe")),
            Triple(PlayerPosition.LW, 11, listOf("Thabang Mabena", "Mlungisi Zungu")),
            // 4 substitutes
            Triple(PlayerPosition.GK, 16, listOf("Lebohang Mashego", "Sfiso Mngomezulu")),
            Triple(PlayerPosition.CB, 14, listOf("Thokozani Vilakazi", "Gcina Buthelezi")),
            Triple(PlayerPosition.CM, 15, listOf("Nhlakanipho Ntuli", "Phumlani Mthembu")),
            Triple(PlayerPosition.ST, 17, listOf("Sphiwe Mokoena", "Luyanda Gwala"))
        )

        return namesByPos.mapIndexed { index, (pos, shirtNo, names) ->
            val isStarter = index < 11
            val ratingVariance = if (isStarter) (-2..2).random() else (-4..-1).random()
            val ovr = (baseOvr + ratingVariance).coerceIn(60, 92)
            val name = names[index % names.size]

            PlayerEntity(
                id = "${team.id}_p_${index + 1}",
                teamId = team.id,
                name = name,
                position = pos,
                jerseyNumber = shirtNo,
                age = (19..34).random(),
                overall = ovr,
                pace = (ovr + (-5..5).random()).coerceIn(55, 95),
                shooting = if (pos == PlayerPosition.ST || pos == PlayerPosition.LW || pos == PlayerPosition.RW || pos == PlayerPosition.CAM)
                    (ovr + (-3..4).random()).coerceIn(60, 92) else (ovr - 20).coerceAtLeast(30),
                passing = (ovr + (-4..3).random()).coerceIn(50, 90),
                dribbling = (ovr + (-4..4).random()).coerceIn(50, 92),
                defending = if (pos == PlayerPosition.CB || pos == PlayerPosition.RB || pos == PlayerPosition.LB || pos == PlayerPosition.CDM)
                    (ovr + (-2..4).random()).coerceIn(65, 90) else (ovr - 22).coerceAtLeast(35),
                physical = (ovr + (-3..4).random()).coerceIn(60, 92),
                stamina = (75..92).random(),
                marketValue = (ovr * 150_000L).coerceAtLeast(1_500_000L),
                weeklyWage = (ovr * 600L).coerceAtLeast(15_000L),
                contractYearsRemaining = (1..3).random(),
                isCaptain = index == 2,
                isStartingEleven = isStarter
            )
        }
    }
}
