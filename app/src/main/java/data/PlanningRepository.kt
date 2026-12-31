package com.labtech.autoplanning.data

import androidx.room.withTransaction
import com.labtech.autoplanning.domain.CalculPlanning

class PlanningRepository(private val db: AppDatabase) {

    suspend fun ajouterReleve(vehiculeId: Int, km: Int, date: Long) = db.withTransaction {
        val vehicule = db.vehiculeDao().parId(vehiculeId)
        val dernierKm = db.releveDao().dernier(vehiculeId)?.kilometrage ?: vehicule.kmInitial
        require(km >= dernierKm) { "Kilométrage inférieur au précédent" }

        db.releveDao().ajouter(Releve(vehiculeId = vehiculeId, date = date, kilometrage = km))
        recalculer(vehicule, km, date)
    }

    private suspend fun recalculer(vehicule: Vehicule, kmActuel: Int, aujourdhui: Long) {
        val jours = ((aujourdhui - vehicule.dateMiseEnService) / 86_400_000L).coerceAtLeast(1)
        val kmParJour = kmActuel.toDouble() / jours
        val faites = db.interventionDao().parVehicule(vehicule.id)

        val lignes = db.regleEntretienDao().parModele(vehicule.modeleId).flatMap { regle ->
            val derniere = faites.firstOrNull { it.typeId == regle.typeId }
            CalculPlanning.prochaines(
                derniere?.date ?: vehicule.dateMiseEnService,
                derniere?.kilometrage ?: vehicule.kmInitial,
                kmActuel, aujourdhui, kmParJour,
                regle.intervalleKm, regle.intervalleMois
            ).map {
                Planning(
                    vehiculeId = vehicule.id, typeId = regle.typeId,
                    garageId = vehicule.garageId, datePrevue = it.date, kmPrevu = it.km
                )
            }
        }
        db.planningDao().supprimer(vehicule.id)
        db.planningDao().ajouter(lignes)
    }
}

