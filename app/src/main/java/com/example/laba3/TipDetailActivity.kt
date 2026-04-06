package com.example.laba3

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class TipDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tip_detail)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.detail_toolbar_title)

        val dayNumber = intent.getIntExtra(EXTRA_DAY_NUMBER, 1)
        val titleResId = intent.getIntExtra(EXTRA_TITLE_RES_ID, 0)
        val detailResId = intent.getIntExtra(EXTRA_DETAIL_RES_ID, 0)
        val imageResId = intent.getIntExtra(EXTRA_IMAGE_RES_ID, 0)

        val ivDetailImage = findViewById<ImageView>(R.id.ivDetailImage)
        val tvDetailDay = findViewById<TextView>(R.id.tvDetailDay)
        val tvDetailTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvDetailDescription = findViewById<TextView>(R.id.tvDetailDescription)

        ivDetailImage.setImageResource(imageResId)
        tvDetailDay.text = getString(R.string.day_format, dayNumber)
        tvDetailTitle.text = getString(titleResId)
        tvDetailDescription.text = getString(detailResId)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    companion object {
        const val EXTRA_DAY_NUMBER = "day_number"
        const val EXTRA_TITLE_RES_ID = "title_res_id"
        const val EXTRA_DETAIL_RES_ID = "detail_res_id"
        const val EXTRA_IMAGE_RES_ID = "image_res_id"
    }
}
