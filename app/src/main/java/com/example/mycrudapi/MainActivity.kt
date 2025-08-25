package com.example.mycrudapi

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject
class MainActivity : BaseActivity() {
    lateinit var recyclerView: RecyclerView
    private lateinit var productsListAdapter: ProductsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.productsRecycler)
        productsListAdapter = ProductsAdapter( productsList ) { position ->
            toastIt("You selected position: $position")
            //perform show record
            val intent = Intent(this, ShowProduct::class.java)
            currentRecord = position
            startActivity(intent)
        }
        toastIt("Created ListAPI")

        recyclerView.layoutManager = LinearLayoutManager(applicationContext)
        recyclerView.itemAnimator = DefaultItemAnimator()
        recyclerView.adapter = productsListAdapter
        getAPIData()
    }

    fun toAddRecordOnClick(v: View){
        val intent = Intent(this, AddProduct::class.java)
        startActivity(intent)
    }

    fun scrollToTopOnClick( v: View ){
        recyclerView.smoothScrollToPosition(0)
    }

    fun scrollToBottomOnClick( v: View ){
        recyclerView.smoothScrollToPosition( productsList.size )
    }

    fun getAPIData(){
        //clear old list from recycler
        productsList.clear()
        //Instantiate the RequestQueue.
        val queue = Volley.newRequestQueue(this)

        //Request a string response from provided URL.
        val stringRequest = JsonArrayRequest(
            Request.Method.GET,
            baseUrl,
            null, //JSON request Object
            { response ->
                for ( i in 0 until response.length() ){
                    val product: JSONObject = response.getJSONObject(i)
                    val id = product.getInt("id")
                    val name = product.getString("name")
                    val description = product.getString("description")
                    val price = product.getString("price")
                    val rating = product.getString("rating")
                    val image = product.getString("image")
                    val created_at = product.getString("created_at")
                    val updated_at = product.getString("updated_at")
                    //Create Object
                    val productsItem = ProductsItem( id, name, description, price, rating, image, updated_at, created_at )
                    //Add to Products List
                    productsList.add( productsItem )
                }
                productsListAdapter.notifyDataSetChanged()
                //Display the first 500 characters of the response string.
                Log.i("CRUDapi", "Response is: $response" )
            },
            {
                Log.i("CRUDapi", "It no worky - ${it.message}" )
            })
        //Prevent App from caching to make request from server every time
        stringRequest.setShouldCache(false)
        //Add the request to the RequestQueue.
        queue.add(stringRequest)
    }

    fun addMockDataOnClick(v: View){
        val queue = Volley.newRequestQueue(this)

        //Write the edited product to the online database:
        val request: StringRequest = object : StringRequest(
            Method.POST,
            "$baseUrl/factory_create",

            { response ->
                //Display the first 500 characters of the response string.
                Log.i("CRUDapi", response)
            },
            { error ->
                Log.i("CRUDapi", "$error" )
            }){}
        //Prevent App from caching to make request from server every time
        request.setShouldCache(false)
        //Add the request to the RequestQueue.
        queue.add(request)

        getAPIData()
    }

    fun clearDataOnClick(v: View) {
        val builder = android.app.AlertDialog.Builder(this)
        builder.setMessage("Are you sure you want to delete ALL THE RECORDS?")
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
                    baseUrl,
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

                productsList.clear()
                productsListAdapter.notifyDataSetChanged()
            }
            .setNegativeButton("No") { dialog, which ->
                //Perform something
                toastIt("You canceled")
                dialog.cancel()
            }
            .create()
            .show()
    }
}