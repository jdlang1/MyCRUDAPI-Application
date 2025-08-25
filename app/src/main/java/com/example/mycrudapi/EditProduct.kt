package com.example.mycrudapi

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.EditText
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley

class EditProduct : BaseActivity() {
    lateinit var edtTxtName: EditText
    lateinit var edtTxtDescription: EditText
    lateinit var edtTxtPrice: EditText
    lateinit var edtTxtRating: EditText
    lateinit var edtTxtImage: EditText

    lateinit var name: String
    lateinit var description: String
    lateinit var rating: String
    lateinit var price: String
    lateinit var image: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_product)

        edtTxtName = findViewById(R.id.edtTxtEditName)
        edtTxtDescription = findViewById(R.id.edtTxtEditDescription)
        edtTxtPrice = findViewById(R.id.edtTxtEditPrice)
        edtTxtRating = findViewById(R.id.edtTxtEditRating)
        edtTxtImage = findViewById(R.id.edtTxtEditImage)

        var product =  productsList[ currentRecord ]

        edtTxtName.setText(product.name)
        edtTxtDescription.setText(product.description)
        edtTxtPrice.setText(product.price)
        edtTxtRating.setText(product.rating)
        edtTxtImage.setText(product.image)

    }

    fun saveChangesOnClick( v: View ) {
        name = edtTxtName.text.toString()
        description = edtTxtDescription.text.toString()
        rating = edtTxtRating.text.toString()
        price = edtTxtPrice.text.toString()
        image = edtTxtImage.text.toString()

        if (description.trim() == "" ) {
            description = "Description N/A"
        }
        if (image.trim() == "" ) {
            image = "No Image"
        }

        if (fieldsValidation(name, price, rating)) {
            //Format Price
            price = String.format("%.2f", price.toDouble())

            //Update record Item
            var product = productsList[currentRecord]
            product.name = name
            product.description = description
            product.price = price
            product.rating = rating
            product.image = image
            //product.dateModified = formattedDate
//            product.dateCreated =
            productsList[currentRecord] = product

            //writeRecordsToFile()

            //Instantiate the RequestQueue.
            val queue = Volley.newRequestQueue(this)

            //Write the edited product to the online database:
            val request: StringRequest = object : StringRequest(
                Method.PUT,
                "$baseUrl/${product.recordID}",

                { response ->
                    //Display the first 500 characters of the response string.
                    Log.i("CRUDapi", response)
                },
                { error ->
                    Log.i("CRUDapi", "$error" )
                }){
                override fun getParams(): MutableMap<String, String>? {
                    val params: MutableMap<String, String> = HashMap()
                    params["name"] = product.name
                    params["description"] = product.description
                    params["price"] = product.price
                    params["rating"] = product.rating
                    params["image"] = product.image
                    //params["dateModified"] = product.dateModified
                    return params
                }
            }
            //Prevent App from caching to make request from server every time
            request.setShouldCache(false)
            //Add the request to the RequestQueue.
            queue.add(request)

            val intent = Intent(this, ShowProduct::class.java)
            startActivity(intent)
        }
    }

    fun showAllRecordsOnClick(v: View){
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }
}