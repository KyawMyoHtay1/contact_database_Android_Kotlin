package uk.ac.greenwich.kyawmyohtay.contactdatabaseapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import android.content.Intent
import uk.ac.greenwich.kyawmyohtay.contactdatabaseapp.database.*

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var contactDao: ContactDao

    // List of avatar items with names and images
    private val avatarItems = listOf(
        AvatarSpinnerAdapter.AvatarItem("Professional", R.drawable.avatar1),
        AvatarSpinnerAdapter.AvatarItem("Casual", R.drawable.avatar2),
        AvatarSpinnerAdapter.AvatarItem("Creative", R.drawable.avatar3),
        AvatarSpinnerAdapter.AvatarItem("Friendly", R.drawable.avatar4),
        AvatarSpinnerAdapter.AvatarItem("Modern", R.drawable.avatar5),
        AvatarSpinnerAdapter.AvatarItem("Energetic", R.drawable.avatar6)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // Hide ActionBar title since we have a header card
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // Connect to the database
        db = DatabaseFactory.getDatabase(this)
        contactDao = db.contactDao()

        // Find UI elements
        val editName = findViewById<EditText>(R.id.editName)
        val editDob = findViewById<EditText>(R.id.editDob)
        val editEmail = findViewById<EditText>(R.id.editEmail)
        val spinnerAvatar = findViewById<Spinner>(R.id.spinnerAvatar)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnView = findViewById<Button>(R.id.btnView)

        // Setup Spinner with custom avatar adapter
        spinnerAvatar.adapter = AvatarSpinnerAdapter(this, avatarItems)

        // When Save button clicked
        btnSave.setOnClickListener {
            val name = editName.text.toString().trim()
            val dob = editDob.text.toString().trim()
            val email = editEmail.text.toString().trim()
            val selectedAvatar = avatarItems[spinnerAvatar.selectedItemPosition]
            val avatarResId = selectedAvatar.imageResId

            if (name.isEmpty() || dob.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, getString(R.string.fill_all_fields), Toast.LENGTH_SHORT).show()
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
                    Toast.makeText(this@MainActivity, getString(R.string.contact_saved_success), Toast.LENGTH_SHORT).show()
                    editName.text.clear()
                    editDob.text.clear()
                    editEmail.text.clear()
                    spinnerAvatar.setSelection(0)
                }
            }
        }

        // Navigate to list screen
        btnView.setOnClickListener {
            startActivity(Intent(this, ContactListActivity::class.java))
        }
    }
}
