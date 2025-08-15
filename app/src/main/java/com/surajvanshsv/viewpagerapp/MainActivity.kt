package com.surajvanshsv.viewpagerapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    lateinit var viewPager2 : ViewPager2
    lateinit var myPageAdapter: MyPageAdapter
    lateinit var tabLayout: TabLayout
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var arrayList =arrayOf("My App","Coding","Last Advice")

        // initialize the view pager
        viewPager2 = findViewById<ViewPager2>(R.id.viewPager2)
        viewPager2.orientation = ViewPager2.ORIENTATION_HORIZONTAL

        // add fragements to the list of adapter class
        myPageAdapter = MyPageAdapter(supportFragmentManager,lifecycle)
        myPageAdapter.addFragmentToList(FragmentOne())
        myPageAdapter.addFragmentToList(FragmentTwo())
        myPageAdapter.addFragmentToList(FragmentThree())

        // connecting the adapter to view pager
        viewPager2.adapter = myPageAdapter

        // connecting tablayout with view pager
        tabLayout = findViewById<TabLayout>(R.id.tablayout)
        TabLayoutMediator(
            tabLayout,
            viewPager2
        ){
            tab,position ->
            // customised tab labels if needed
            tab.text = arrayList[position]
        }.attach()


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}