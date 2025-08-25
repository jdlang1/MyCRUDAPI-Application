package com.example.mycrudapi

class ProductsItem(var recordID: Int, var name: String, var description: String, var price: String, var rating: String, var image: String, var dateModified: String, var dateCreated: String) {
    fun toCSV(): String{
        return "$recordID,$name,$description,$price,$rating,$image,$dateModified,$dateCreated"
    }
    override fun toString(): String{
        return "$name : $description"
    }
}