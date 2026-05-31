package com.app.crudrealtimeadmin

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.crudrealtimeadmin.databinding.ActivityUpdateBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class UpdateActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUpdateBinding
    private lateinit var database: DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpdateBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.update.setOnClickListener {
            if (binding.vehicleNumber.text.isNotEmpty()) {
                binding.update.visibility = View.GONE
                binding.loader.visibility = View.VISIBLE
                database = FirebaseDatabase.getInstance().getReference("Vehicle")
                database.child(binding.vehicleNumber.text.toString()).get().addOnSuccessListener {
                    if (it.exists()) {
                        val ownerName = binding.ownerName.text.toString()
                        val vehicleNumber = it.child("vehicleNumber").value.toString()
                        val vehicleModel = binding.vehicleModel.text.toString()
                        val vehicleBrand = binding.vehicleBrand.text.toString()
                        val vehicleRto = binding.vehicleRtoBrand.text.toString()

                        val vehicleData = mapOf<String, String>(
                            "ownerName" to ownerName,
                            "vehicleModel" to vehicleModel,
                            "vehicleBrand" to vehicleBrand,
                            "vehicleRto" to vehicleRto
                        )
                        database.child(vehicleNumber).updateChildren(vehicleData)
                            .addOnSuccessListener {
                                Toast.makeText(this, "Success", Toast.LENGTH_LONG).show()
                                binding.ownerName.text.clear()
                                binding.vehicleNumber.text.clear()
                                binding.vehicleBrand.text.clear()
                                binding.vehicleRtoBrand.text.clear()
                                binding.vehicleModel.text.clear()

                                binding.update.visibility = View.VISIBLE
                                binding.loader.visibility = View.GONE

                            }
                    } else {
                        Toast.makeText(this, "Invalid Number", Toast.LENGTH_LONG).show()

                        binding.update.visibility = View.VISIBLE
                        binding.loader.visibility = View.GONE

                    }
                }.addOnFailureListener {

                    binding.update.visibility = View.VISIBLE
                    binding.loader.visibility = View.GONE
                    Toast.makeText(this, "Invalid Number", Toast.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(this, "Enter All Fields", Toast.LENGTH_LONG).show()
            }
        }


    }
}