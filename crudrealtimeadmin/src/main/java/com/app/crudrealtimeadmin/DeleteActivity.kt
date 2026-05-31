package com.app.crudrealtimeadmin

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.crudrealtimeadmin.databinding.ActivityDeleteBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class DeleteActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDeleteBinding
    private lateinit var database: DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDeleteBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.delete.setOnClickListener {
            if (binding.vehicleNumber.text.isNotEmpty()) {

                binding.loader.visibility = View.VISIBLE
                binding.delete.visibility = View.GONE

                database = FirebaseDatabase.getInstance().getReference("Vehicle")

                database.child(binding.vehicleNumber.text.toString()).get().addOnSuccessListener {
                    if (it.exists()) {
                        database.child(it.child("vehicleNumber").value.toString()).removeValue()
                            .addOnSuccessListener {
                                binding.vehicleNumber.text.clear()
                                Toast.makeText(this, "Success", Toast.LENGTH_SHORT).show()


                                binding.loader.visibility = View.GONE
                                binding.delete.visibility = View.VISIBLE

                            }.addOnFailureListener {
                            Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show()


                            binding.loader.visibility = View.GONE
                            binding.delete.visibility = View.VISIBLE
                        }
                    } else {
                        Toast.makeText(this, "Invalid Vehicle Number", Toast.LENGTH_SHORT).show()

                        binding.loader.visibility = View.GONE
                        binding.delete.visibility = View.VISIBLE
                    }
                }.addOnFailureListener {
                    Toast.makeText(this, "Invalid Vehicle Number", Toast.LENGTH_SHORT).show()


                    binding.loader.visibility = View.GONE
                    binding.delete.visibility = View.VISIBLE
                }


            } else {
                Toast.makeText(this, "Enter Vehicle Number", Toast.LENGTH_SHORT).show()
            }
        }

    }
}