package com.example.mindxsupport.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.mindxsupport.R
import com.example.mindxsupport.fragments.AnalyticsFragment
import com.example.mindxsupport.fragments.ChatsFragment
import com.example.mindxsupport.fragments.CustomersFragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        // Set default fragment and initial title
        toolbar.title = getString(R.string.nav_chats)
        loadFragment(ChatsFragment())

        bottomNav.setOnItemSelectedListener {
            when(it.itemId) {
                R.id.nav_chats -> {
                    toolbar.title = getString(R.string.nav_chats)
                    loadFragment(ChatsFragment())
                }
                R.id.nav_customers -> {
                    toolbar.title = getString(R.string.nav_customers)
                    loadFragment(CustomersFragment())
                }
                R.id.nav_analytics -> {
                    toolbar.title = getString(R.string.nav_analytics)
                    loadFragment(AnalyticsFragment())
                }
            }
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.frameLayout, fragment)
            .commit()
    }
}