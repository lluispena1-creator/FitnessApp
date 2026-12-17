package org.insbaixcamp.appfitness.data

data class Routine (
    var id: String,
    var name: String,
    //var description: String
    var exercises: List<Exercise>,
)

data class Exercice(
    var id: String,
    var name: String,
    var exerciseId: String,
    var sets: Int,
    var reps: Int,
    var restSecons: Int
)