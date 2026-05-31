package com.app.crud_firebase

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.crud_firebase.databinding.ActivityMainBinding
import com.google.firebase.Firebase
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
    private lateinit var database : DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.search.setOnClickListener {
            if(binding.vehicleNumberField.text.isNotEmpty()) {
                binding.loader.visibility = View.VISIBLE
                binding.search.visibility = View.GONE

                database = FirebaseDatabase.getInstance().getReference("Vehicle")
                database.child(binding.vehicleNumberField.text.toString()).get().addOnSuccessListener {
                    if(it.exists()) {
                        binding.vehicleNumber.text = it.child("vehicleNumber").value.toString()
                        binding.vehicleBrand.text = it.child("vehicleBrand").value.toString()
                        binding.vehicleModel.text = it.child("vehicleModel").value.toString()
                        binding.ownerName.text = it.child("ownerName").value.toString()
                        binding.vehicleRtoBrand.text = it.child("vehicleRto").value.toString()

                        binding.loader.visibility = View.GONE
                        binding.search.visibility = View.VISIBLE

                    } else {
                        binding.loader.visibility = View.GONE
                        binding.search.visibility = View.VISIBLE
                        Toast.makeText(this, "Vehicle Not Found", Toast.LENGTH_SHORT).show()
                    }
                }

            } else {
                Toast.makeText(this, "Enter Vehicle Number", Toast.LENGTH_SHORT).show()
            }
        }
    }
}