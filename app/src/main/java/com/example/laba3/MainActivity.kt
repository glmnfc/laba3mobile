package com.example.laba3

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.title = getString(R.string.main_title)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val tips = TipData.getTips()
        val adapter = TipAdapter(tips) { tip ->
            val intent = Intent(this, TipDetailActivity::class.java).apply {
                putExtra(TipDetailActivity.EXTRA_DAY_NUMBER, tip.dayNumber)
                putExtra(TipDetailActivity.EXTRA_TITLE_RES_ID, tip.titleResId)
                putExtra(TipDetailActivity.EXTRA_DETAIL_RES_ID, tip.detailResId)
                putExtra(TipDetailActivity.EXTRA_IMAGE_RES_ID, tip.imageResId)
            }
            startActivity(intent)
        }
        recyclerView.adapter = adapter
    }
}
