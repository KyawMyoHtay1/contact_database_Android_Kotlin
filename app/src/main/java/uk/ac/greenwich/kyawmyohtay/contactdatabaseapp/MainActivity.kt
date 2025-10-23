package uk.ac.greenwich.kyawmyohtay.contactdatabaseapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var contactDao: ContactDao

    // List of avatar images from drawable
    private val avatarImages = listOf(
        R.drawable.avatar1,
        R.drawable.avatar2,
        R.drawable.avatar3
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Connect to the database
        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "contact-db"
        ).build()
        contactDao = db.contactDao()

        // Find UI elements
        val editName = findViewById<EditText>(R.id.editName)
        val editDob = findViewById<EditText>(R.id.editDob)
        val editEmail = findViewById<EditText>(R.id.editEmail)
        val spinnerAvatar = findViewById<Spinner>(R.id.spinnerAvatar)
        val btnSave = findViewById<Button>(R.id.btnSave)

        // Setup Spinner with avatar names
        val avatarNames = listOf("Avatar 1", "Avatar 2", "Avatar 3")
        spinnerAvatar.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, avatarNames)

        // When Save button clicked
        btnSave.setOnClickListener {
            val name = editName.text.toString().trim()
            val dob = editDob.text.toString().trim()
            val email = editEmail.text.toString().trim()
            val avatarIndex = spinnerAvatar.selectedItemPosition
            val avatarResId = avatarImages[avatarIndex]

            if (name.isEmpty() || dob.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Create Contact object
            val contact = Contact(
                name = name,
                dob = dob,
                email = email,
                avatarResId = avatarResId
            )

            // Save to database
            lifecycleScope.launch {
                contactDao.insert(contact)
                runOnUiThread {
                    Toast.makeText(this@MainActivity, "Contact saved!", Toast.LENGTH_SHORT).show()
                    editName.text.clear()
                    editDob.text.clear()
                    editEmail.text.clear()
                    spinnerAvatar.setSelection(0)
                }
            }
        }
    }
}
