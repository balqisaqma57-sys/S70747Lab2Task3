package com.example.s70747_lab2_task3


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.widget.ArrayAdapter
import android.widget.SeekBar
import android.widget.Toast
import com.example.s70747_lab2_task3.databinding.ActivityMainBinding // <-- Import penting!

class MainActivity : AppCompatActivity() {

    // 1. Deklarasi View Binding
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 2. Inflate dan setup View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root) // <-- Tiada lagi R.layout.activity_main

        // 3. Setup Spinner (Dropdown)
        val interests = resources.getStringArray(R.array.interests)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, interests)
        binding.actInterest.setAdapter(adapter)

        // 4. Validasi Email
        binding.edtEmail.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val email = s.toString().trim()
                val emailOk = email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
                binding.tilEmail.error = if (emailOk) null else "Invalid email format"
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        // 5. Validasi Password
        binding.edtPassword.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val pass = s.toString().trim()
                binding.tilPassword.error = if (pass.length >= 6) null else "Password too short"
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        // 6. Listener untuk SeekBar
        binding.seekTextSize.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                val size = if (progress < 10) 10 else progress
                binding.tvPreview.textSize = size.toFloat()
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // 7. Listener untuk Button Klik
        binding.btnCreate.setOnClickListener {
            // Baca nilai dari semua widget guna 'binding'
            val email = binding.edtEmail.text.toString().trim()
            val pass = binding.edtPassword.text.toString().trim()
            val interest = binding.actInterest.text.toString().trim()
            val newsletter = if (binding.switchNewsletter.isChecked) "Yes" else "No"

            // Validasi
            val emailOk = email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
            val passOk = pass.length >= 6
            val interestOk = interest.isNotEmpty()

            if (emailOk && passOk && interestOk) {
                // Jika semua OK, papar hasil
                binding.tvResult.text = """
                    ✅ Account Created
                    Email: $email
                    Interest: $interest
                    Newsletter: $newsletter
                """.trimIndent()
                Toast.makeText(this, "Welcome!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}