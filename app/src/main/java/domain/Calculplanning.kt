package com.labtech.autoplanning.domain

import java.util.Calendar

data class Echeance(val date: Long, val km: Int)

object CalculPlanning {
    private const val JOUR = 86_400_000L

    fun prochaines(
        dernierDate: Long, dernierKm: Int,
        kmActuel: Int, aujourdhui: Long, kmParJour: Double,
        intervalleKm: Int, intervalleMois: Int
    ): List<Echeance> {
        require(intervalleKm > 0 && intervalleMois > 0)
        val fin = ajouterMois(aujourdhui, 12)
        val resultat = mutableListOf<Echeance>()
        var date = dernierDate
        var km = dernierKm

        while (true) {
            val parMois = ajouterMois(date, intervalleMois)
            val parKm = if (kmParJour > 0)
                aujourdhui + ((km + intervalleKm - kmActuel) / kmParJour * JOUR).toLong()
            else Long.MAX_VALUE
            val prevue = maxOf(aujourdhui, minOf(parMois, parKm))
            if (prevue > fin) break

            km = kmActuel + ((prevue - aujourdhui).toDouble() / JOUR * kmParJour).toInt()
            date = prevue
            resultat.add(Echeance(date, km))
        }
        return resultat
    }

    private fun ajouterMois(date: Long, mois: Int): Long =
        Calendar.getInstance().apply {
            timeInMillis = date
            add(Calendar.MONTH, mois)
        }.timeInMillis
}