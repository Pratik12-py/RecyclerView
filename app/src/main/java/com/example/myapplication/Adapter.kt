package com.example.myapplication

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.view.menu.MenuView
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder

class Adapter(
    val context: Context,
    val list:List<User>
): RecyclerView.Adapter<Adapter.DemoViewHolder>() {


    inner class DemoViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val number = itemView.findViewById<TextView>(R.id.num)
        val text = itemView.findViewById<TextView>(R.id.text)

        fun bind(user: User){
            number.setText(user.number.toString())
            text.setText(user.name.toString())
        }


    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DemoViewHolder {
        return DemoViewHolder(
            LayoutInflater.from(context).inflate(R.layout.item_layout,parent,false)
        )
    }

    override fun onBindViewHolder(
        holder: DemoViewHolder,
        position: Int
    ) {
        val currentItem = list[position]
        holder.bind(currentItem)


    }

    override fun getItemCount(): Int {
        return list.size
    }

}