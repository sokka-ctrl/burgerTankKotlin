package com.example.burgertankkotlin

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.bergertankkotlin.kotlin.BottomAdapter
import com.example.burgertankkotlin.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate((layoutInflater))
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
       val idem1 = Bottom_menu_items("12$", "Salad Burger", "300г", R.drawable.ic_burger_image, "✚")
       val idem2 = Bottom_menu_items("15$", "Chicken burger", "280г", R.drawable.ic_burger_image, "✚")
       val idem3 = Bottom_menu_items("999$", "Crabs burger", "320г", R.drawable.ic_burger_image, "✚")
       val idem4 = Bottom_menu_items("18$", "Double burger", "400г", R.drawable.ic_burger_image, "✚")


        val recyclerView1: RecyclerView = binding.resyclerVievBottom

 val linearLayoutManager = LinearLayoutManager(applicationContext)
        linearLayoutManager.orientation = LinearLayoutManager.HORIZONTAL

        val array: ArrayList<Bottom_menu_items?> = ArrayList<Bottom_menu_items?>()
        array.add(idem1)
        array.add(idem2)
        array.add(idem3)
        array.add(idem4)
        val bottomAdaptr = BottomAdapter(array as ArrayList<Bottom_menu_items>)
        recyclerView1.adapter = bottomAdaptr
        recyclerView1.layoutManager = linearLayoutManager


    }
}