package com.example.mycrudapi

import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.ImageRequest
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class ShowProduct : BaseActivity() {
    lateinit var product : ProductsItem
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_show_product)

        var img: ImageView = findViewById(R.id.imageView)
        var txtID: TextView = findViewById(R.id.txtID)
        var txtName: TextView = findViewById(R.id.txtName)
        var txtDescription: TextView = findViewById(R.id.txtDescription)
        var txtPrice: TextView = findViewById(R.id.txtPrice)
        var txtRating: TextView = findViewById(R.id.txtRating)
        var txtDateModified: TextView = findViewById(R.id.txtDateModified)
        var txtDateCreated: TextView = findViewById(R.id.txtDateCreated)

        product =  productsList[ currentRecord ]

        txtID.text = product.recordID.toString()
        txtName.text = product.name
        txtDescription.text = product.description.take(25)
        txtPrice.text = product.price
        txtRating.text = product.rating
        txtDateModified.text = product.dateModified
        txtDateCreated.text = product.dateCreated
        //load picture
        loadImage(product.image, img)

    }

    fun editRecordOnClick(v: View){
        val intent = Intent(this, EditProduct::class.java)
        startActivity(intent)
    }

    fun deleteRecordOnClick( v: View ) {

        val builder = android.app.AlertDialog.Builder(this)
        builder.setMessage("Are you sure you want to delete this product?")
            .setCancelable(false)
            .setPositiveButton("Yes") { dialog, which ->
                //Perform something
                toastIt("You want to delete the product")
                //Delete Record
                productsList.removeAt( currentRecord )
                //writeRecordsToFile()

                //Instantiate the RequestQueue.
                val queue = Volley.newRequestQueue(this)
                //Request a string response from provided URL.
                val jsonObjectRequest = JsonObjectRequest(
                    Request.Method.DELETE,
                    "$baseUrl/${product.recordID}",
                    null, //JSON request Object
                    { response ->
                        //Display the first 500 characters of the response string.
                        Log.i("CRUDapi", "Response is: $response" )
                    },
                    {
                        Log.i("CRUDapi", "It no worky - ${it.message}" )
                    })
                //Prevent App from caching to make request from server every time
                jsonObjectRequest.setShouldCache(false)
                //Add the request to the RequestQueue.
                queue.add(jsonObjectRequest)

                //Return to Show Records
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
            }
            .setNegativeButton("No") { dialog, which ->
                //Perform something
                toastIt("You canceled")
                dialog.cancel()
            }
            .create()
            .show()
    }

    fun showAllRecordsOnClick(v: View){
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }

    fun loadImage(url: String, imageView: ImageView){
        //Instantiate Request Queue
        val queue = Volley.newRequestQueue(this)
        //Image Request
        val imageRequest = ImageRequest(url, {
            //Set Bitmap when image loads successfully
            response ->
            imageView.setImageBitmap(response)
        },0,0,
            ImageView.ScaleType.CENTER_INSIDE, Bitmap.Config.RGB_565,
            {
                error ->
                //Handle Error
                error.printStackTrace()
                errorImage(imageView)
        })
        queue.add(imageRequest)
    }

    fun errorImage(imageView: ImageView){
         val errorUrl = "https://www.generationsforpeace.org/wp-content/uploads/2018/03/empty.jpg"
        //Instantiate Request Queue
        val queue = Volley.newRequestQueue(this)
        //Image Request
        val imageRequest = ImageRequest(errorUrl, {
            //Set Bitmap when image loads successfully
                response ->
            imageView.setImageBitmap(response)
        },0,0,
            ImageView.ScaleType.CENTER_INSIDE, Bitmap.Config.RGB_565,
            {
                    error ->
                //Handle Error
                error.printStackTrace()
            })
        queue.add(imageRequest)
    }
}