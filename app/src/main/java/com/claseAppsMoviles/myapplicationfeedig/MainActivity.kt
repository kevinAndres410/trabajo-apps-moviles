package com.claseAppsMoviles.myapplicationfeedig

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Top bar
        setClicksToGoogle(
            R.id.btn_like,
            R.id.btn_chat
        )

        // Historias: registramos tanto el LinearLayout como el ImageButton superpuesto
        setClicksToGoogle(
            R.id.story_self,
            R.id.btn_add_story,
            R.id.story_1,
            R.id.btn_view_story1,
            R.id.story_2,
            R.id.btn_view_story2,
            R.id.story_3,
            R.id.btn_view_story3,

        )


        // Barra inferior
        setClicksToGoogle(
            R.id.nav_home,
            R.id.nav_search,
            R.id.nav_video,
            R.id.nav_shop,
            R.id.nav_profile
        )
    }

    private fun setClicksToGoogle(vararg ids: Int) {
        ids.forEach { id ->
            findViewById<View>(id)
                .setOnClickListener { openGoogle() }
        }
    }

    private fun openGoogle() {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
        startActivity(intent)
    }
}
