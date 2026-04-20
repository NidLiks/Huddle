package com.nidliksteam.huddle.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.nidliksteam.huddle.R
import androidx.recyclerview.widget.RecyclerView
import com.firebase.ui.database.FirebaseRecyclerAdapter
import com.firebase.ui.database.FirebaseRecyclerOptions
import com.nidliksteam.huddle.models.Users

class SearchUserAdapter(options: FirebaseRecyclerOptions<Users>) :
    FirebaseRecyclerAdapter<Users, SearchUserAdapter.UserViewHolder>(options) {

    inner class UserViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val userName = itemView.findViewById<TextView>(R.id.user_name)
        val userNumber = itemView.findViewById<TextView>(R.id.user_number)
    }


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SearchUserAdapter.UserViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.search_user_row,parent,false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: SearchUserAdapter.UserViewHolder,
        position: Int,
        model: Users
    ) {
        holder.userName.text = model.userName
        holder.userNumber.text = model.phoneNumber
    }
}