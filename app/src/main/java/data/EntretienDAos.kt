package com.labtech.autoplanning.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface ReleveDao {
    @Insert
    suspend fun ajouter(releve: Releve): Long

    @Query("SELECT * FROM releve WHERE vehiculeId = :vehiculeId ORDER BY date DESC LIMIT 1")
    suspend fun dernier(vehiculeId: Int): Releve?
}

@Dao
interface TypeEntretienDao {
    @Insert
    suspend fun ajouter(type: TypeEntretien): Long

    @Query("SELECT * FROM type_entretien ORDER BY libelle")
    suspend fun lister(): List<TypeEntretien>
}

@Dao
interface RegleEntretienDao {
    @Insert
    suspend fun ajouter(regle: RegleEntretien)

    @Query("SELECT * FROM regle_entretien WHERE modeleId = :modeleId")
    suspend fun parModele(modeleId: Int): List<RegleEntretien>
}

@Dao
interface InterventionDao {
    @Insert
    suspend fun ajouter(intervention: Intervention): Long

    @Query("SELECT * FROM intervention WHERE vehiculeId = :vehiculeId ORDER BY date DESC")
    suspend fun parVehicule(vehiculeId: Int): List<Intervention>
}

@Dao
interface PlanningDao {
    @Insert
    suspend fun ajouter(lignes: List<Planning>)

    @Query("DELETE FROM planning WHERE vehiculeId = :vehiculeId")
    suspend fun supprimer(vehiculeId: Int)

    @Query("SELECT * FROM planning WHERE vehiculeId = :vehiculeId ORDER BY datePrevue")
    suspend fun parVehicule(vehiculeId: Int): List<Planning>

    @Query("SELECT * FROM planning WHERE datePrevue BETWEEN :debut AND :fin ORDER BY datePrevue")
    suspend fun entre(debut: Long, fin: Long): List<Planning>

    @Query("SELECT * FROM planning WHERE datePrevue < :limite ORDER BY datePrevue")
    suspend fun alertes(limite: Long): List<Planning>
    @Query("SELECT * FROM planning WHERE garageId = :garageId")
    suspend fun parGarage(garageId: Int): List<Planning>

    @Update
    suspend fun modifier(lignes: List<Planning>)
}

