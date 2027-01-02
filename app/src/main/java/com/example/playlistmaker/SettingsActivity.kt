package com.example.playlistmaker

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val backButton = findViewById<ImageView>(R.id.back_button)
        backButton.setOnClickListener {
            finish()
        }
        val shareButton = findViewById<TextView>(R.id.share_button)
        shareButton.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            shareIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.link_practicum))
            startActivity(Intent.createChooser(shareIntent, getString(R.string.share_app)))
        }
        val supportButton = findViewById<TextView>(R.id.support_button)
        supportButton.setOnClickListener {
        val supportIntent = Intent(Intent.ACTION_SENDTO)
            supportIntent.data = Uri.parse("mailto:${getString(R.string.mail)}")
            supportIntent.putExtra(Intent.EXTRA_SUBJECT,getString(R.string.theme_of_mail))
            supportIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.text_of_mail))
            startActivity(supportIntent)
        }
        val agreementButton = findViewById<TextView>(R.id.agreement_button)
        agreementButton.setOnClickListener {
            val agreementIntent = Intent(Intent.ACTION_VIEW)
            agreementIntent.data = Uri.parse(getString(R.string.web_link))
            startActivity(agreementIntent)
        }
    }
}