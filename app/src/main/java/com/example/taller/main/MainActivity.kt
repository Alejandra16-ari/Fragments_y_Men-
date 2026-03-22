package com.example.taller.main

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.drawerlayout.widget.DrawerLayout
import com.example.taller.R
import com.example.taller.main.productos.CarritoFragment
import com.example.taller.main.productos.CatalogoFragment
import com.example.taller.main.productos.FavoritosFragment
import com.example.taller.main.productos.HomeFragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        drawerLayout = findViewById(R.id.drawer_layout)
        val bottomNav = findViewById<BottomNavigationView>(R.id.botton_nav)
        val navView = findViewById<NavigationView>(R.id.nav_view)

        setSupportActionBar(toolbar)

        val toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )

        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, HomeFragment())
            .commit()

        bottomNav.setOnItemSelectedListener {
            when (it.itemId) {

                R.id.nav_home -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, HomeFragment())
                        .commit()
                }

                R.id.nav_catalogo -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, CatalogoFragment())
                        .commit()
                }

                R.id.nav_favoritos -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, FavoritosFragment())
                        .commit()
                }

                R.id.nav_carrito -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, CarritoFragment())
                        .commit()
                }
            }
            true
        }

        navView.setNavigationItemSelectedListener {
            when (it.itemId) {

                R.id.drawer_catalogo -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, CatalogoFragment())
                        .commit()
                }

                R.id.drawer_favoritos -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, FavoritosFragment())
                        .commit()
                }

                R.id.drawer_carrito -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, CarritoFragment())
                        .commit()
                }

                R.id.drawer_compras -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, HomeFragment())
                        .commit()
                }
            }

            drawerLayout.closeDrawers()
            true
        }
    }
}