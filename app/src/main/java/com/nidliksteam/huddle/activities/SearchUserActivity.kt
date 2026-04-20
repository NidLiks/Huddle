package com.nidliksteam.huddle.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.firebase.ui.database.FirebaseRecyclerOptions
import com.google.firebase.database.FirebaseDatabase
import com.nidliksteam.huddle.R
import com.nidliksteam.huddle.adapters.SearchUserAdapter
import com.nidliksteam.huddle.databinding.ActivitySearchUserBinding
import com.nidliksteam.huddle.models.Users

class SearchUserActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySearchUserBinding
    private lateinit var adapter: SearchUserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySearchUserBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.searchBtn.setOnClickListener {
            val searchText = binding.etSearch.text.toString()

            if (searchText.isEmpty()){
                binding.etSearch.error = "Пожалуйста, введите юзернейм!"
            } else {
                setupSearchRecyclerView(searchText)
            }
        }
    }

    private fun setupSearchRecyclerView(searchText: String) {
        val query = FirebaseDatabase.getInstance().getReference("AllUsers")
            .child("Users")
            .orderByChild("userName")
            .startAt(searchText)
            .endAt(searchText + "\uf8ff")

        val option = FirebaseRecyclerOptions.Builder<Users>()
            .setQuery(query, Users::class.java)
            .build()

        adapter = SearchUserAdapter(option)
        binding.userList.layoutManager = LinearLayoutManager(this)
        binding.userList.adapter = adapter
        adapter.startListening()
    }

    override fun onStart() {
        super.onStart()
        if (::adapter.isInitialized) {
            adapter.startListening()
        }
    }

    override fun onStop() {
        super.onStop()
        if (::adapter.isInitialized) {
            adapter.stopListening()
        }
    }

    override fun onLowMemory() {
        super.onLowMemory()
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}