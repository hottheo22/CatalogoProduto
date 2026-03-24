package com.example.productcatalog

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.productcatalog.databinding.ActivityMainBinding
import com.example.productcatalog.model.Category
import com.example.productcatalog.ui.ProductListFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNavigation()

        if (savedInstanceState == null) {
            loadFragment(ProductListFragment.newInstance(Category.ALL))
            binding.bottomNavigation.selectedItemId = R.id.nav_all
        }
    }

    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            val fragment = when (item.itemId) {
                R.id.nav_all -> ProductListFragment.newInstance(Category.ALL)
                R.id.nav_electronics -> ProductListFragment.newInstance(Category.ELECTRONICS)
                R.id.nav_clothing -> ProductListFragment.newInstance(Category.CLOTHING)
                R.id.nav_books -> ProductListFragment.newInstance(Category.BOOKS)
                else -> return@setOnItemSelectedListener false
            }
            loadFragment(fragment)
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
