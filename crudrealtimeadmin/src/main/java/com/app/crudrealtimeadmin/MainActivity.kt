package com.app.crudrealtimeadmin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.crudrealtimeadmin.databinding.ActivityMainBinding
import com.google.firebase.Firebase
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var database: DatabaseReference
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

        binding.upload.setOnClickListener {
            val ownerName = binding.ownerName.text.toString()
            val vehicleNumber = binding.vehicleNumber.text.toString()
            val vehicleModel = binding.vehicleModel.text.toString()
            val vehicleBrand = binding.vehicleBrand.text.toString()
            val vehicleRto = binding.vehicleRtoBrand.text.toString()

            if (ownerName.isNotEmpty() && vehicleNumber.isNotEmpty() && vehicleModel.isNotEmpty() && vehicleBrand.isNotEmpty() && vehicleRto.isNotEmpty()) {
                database = FirebaseDatabase.getInstance().getReference("Vehicle")
                database.child(vehicleNumber).setValue(
                    VehicleModel(
                        ownerName, vehicleNumber, vehicleModel, vehicleBrand, vehicleRto
                    )
                ).addOnSuccessListener {
                    binding.ownerName.text?.clear()
                    binding.vehicleNumber.text?.clear()
                    binding.vehicleModel.text?.clear()
                    binding.vehicleBrand.text?.clear()
                    binding.vehicleRtoBrand.text?.clear()

                    Toast.makeText(this, "Uploaded", Toast.LENGTH_SHORT).show()
                }.addOnFailureListener {
                    Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show()

                }
            }
        }
        binding.update.setOnClickListener {
            val intent = Intent(this, UpdateActivity::class.java)
            startActivity(intent)
        }

        binding.delete.setOnClickListener {
            val intent = Intent(this, DeleteActivity::class.java)
            startActivity(intent)
        }

    }
}