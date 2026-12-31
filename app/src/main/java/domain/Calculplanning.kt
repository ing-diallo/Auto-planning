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
            val echeance = minOf(parMois, parKm)
            if (echeance > fin) break

            date = maxOf(echeance, aujourdhui)   // base du prochain entretien
            km = kmActuel + ((date - aujourdhui).toDouble() / JOUR * kmParJour).toInt()
            resultat.add(Echeance(echeance, km))  // vraie date, même dépassée
        }
        return resultat
    }

    private fun ajouterMois(date: Long, mois: Int): Long =
        Calendar.getInstance().apply {
            timeInMillis = date
            add(Calendar.MONTH, mois)
        }.timeInMillis
}