package models

case class Recipe(
                 id: Long,
                 name: String,
                 description: String,
                 preparationTime: Int,
                 cookingTime: Int,
                 servings: Int,
                 difficulty: String,
                 instructions: String
                 )
