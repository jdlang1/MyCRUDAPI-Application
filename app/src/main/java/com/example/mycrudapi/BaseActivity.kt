package com.example.mycrudapi

import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

var productsList = ArrayList<ProductsItem>()
var currentRecord = 0
var firstTime = 0
var productID = 0

const val baseUrl = "https://crudapi.joshlang.dev/api/products"

//var recordId = 1

open class BaseActivity() : AppCompatActivity() {
    //Create date
    //val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'.000000Z'")
    //val formattedDate = ZonedDateTime.now().plusHours(8).format( formatter )

    open fun toastIt(msg: String?){
        Toast.makeText(
            applicationContext,
            msg, Toast.LENGTH_SHORT
        ).show()
    }

    fun validation(message: String){
        val builder = android.app.AlertDialog.Builder(this)
        builder.setMessage(message)
            .setCancelable(false)
            .setNegativeButton("OK") { dialog, which ->
                //Perform something
                //toastIt("You canceled")
                dialog.cancel()
            }
            .create()
            .show()
    }

    fun fieldsValidation(name: String, price: String, rating: String): Boolean{
        var validation = false
        var validationString = ""
        var nameValidation = false
        var ratingValidation = false
        var priceValidation = false
        //Validate Name
        if(name == ""){
            validationString = "Please Enter a Name\n"
        } else nameValidation = true
        //Validate Price
        if( price == "" ){
            validationString += "Please Enter a Price\n"
        } else {
            val priceCheck = price.toDoubleOrNull()
            if (priceCheck == null){
                validationString += "Please Enter a Valid Price (e.g. $9.99)\n"
            } else priceValidation = true
        }
        //Validate Rating
        if( rating == "" ){
            validationString += "Please Enter a Rating"
        } else {
            val ratingCheck = rating.toIntOrNull()
            if (ratingCheck == null){
                validationString += "Please Enter a Valid Rating (1-5)"
            } else if (rating.toInt() !in (1..5)) {
                validationString += "Please Enter a Valid Rating (1-5)"
            } else ratingValidation = true
        }
        if(nameValidation && priceValidation && ratingValidation) {
            validation = true
        }
        //Validation error
        if (!validation) {
            validation(validationString)
        }
        return validation
    }
}