package com.example.mycrudapi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductsAdapter( private var recordsList: List<ProductsItem>,
    //lambda function
                                private val listener : (position: Int) -> Unit) :
    RecyclerView.Adapter<ProductsAdapter.MyViewHolder>() {


    inner class MyViewHolder(view: View): RecyclerView.ViewHolder(view),
        View.OnClickListener{
        var name: TextView = view.findViewById(R.id.recordNameText)
        var description: TextView = view.findViewById(R.id.recordDescriptionText)
        var price: TextView = view.findViewById(R.id.recordPriceText)
        var rating: TextView = view.findViewById(R.id.recordRatingText)

        init {
            itemView.setOnClickListener( this )
        }

        override fun onClick( v: View ){
            listener( adapterPosition )
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewTyoe: Int): MyViewHolder{
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.product_item, parent, false)
        return MyViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int){
        val recordItem = recordsList[position]
        holder.name.text = recordItem.name
        holder.description.text = recordItem.description
        holder.price.text = recordItem.price
        holder.rating.text = recordItem.rating
    }

    override fun getItemCount(): Int{
        return recordsList.size
    }
}
