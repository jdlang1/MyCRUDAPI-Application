package com.example.mycrudapi

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.EditText
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley

class AddProduct : BaseActivity() {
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
        setContentView(R.layout.activity_add_product)

        edtTxtName = findViewById(R.id.edtTxtAddName)
        edtTxtDescription = findViewById(R.id.edtTxtAddDescription)
        edtTxtPrice = findViewById(R.id.edtTxtAddPrice)
        edtTxtRating = findViewById(R.id.edtTxtAddRating)
        edtTxtImage = findViewById(R.id.edtTxtAddImage)
        toastIt("In Add Record")
        //find ID
        val lastProduct = productsList[productsList.size - 1]
        val nextID =  lastProduct.recordID + 1
        if (nextID > productID){
            productID = nextID
        }

    }

    fun addRecordOnClick(v: View) {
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

            //Instantiate the RequestQueue.
            val queue = Volley.newRequestQueue(this)

            //Write the edited product to the online database:
            val request: StringRequest = object : StringRequest(
                Method.POST,
                baseUrl,

                { response ->
                    //Display the first 500 characters of the response string.
                    Log.i("CRUDapi", response)
                },
                { error ->
                    Log.i("CRUDapi", "$error" )
                }){
                override fun getParams(): MutableMap<String, String>? {
                    val params: MutableMap<String, String> = HashMap()
                    params["name"] = name
                    params["description"] = description
                    params["price"] = price
                    params["rating"] = rating
                    params["image"] = image

                    return params
                }
            }
            //Prevent App from caching to make request from server every time
            request.setShouldCache(false)
            //Add the request to the RequestQueue.
            queue.add(request)

            //Switch to Main Activity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }

    fun showAllRecordsOnClick(v: View) {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }
}