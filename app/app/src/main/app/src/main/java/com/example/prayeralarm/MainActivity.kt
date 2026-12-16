package com.example.prayeralarm

import android.app.Activity
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import android.graphics.Color
import android.graphics.Typeface

class MainActivity : Activity() {

    private val prayers = listOf("الفجر", "الظهر", "العصر", "المغرب", "العشاء")
    private val times = mutableMapOf<String, String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 30, 24, 30)
            setBackgroundColor(Color.rgb(15, 25, 22))
        }

        val title = TextView(this).apply {
            text = "منبّه صلاتي"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
        }

        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "اضبط مواقيت صلواتك"
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        root.addView(subtitle)

        prayers.forEachIndexed { index, prayer ->

            val button = Button(this).apply {
                text = "$prayer  -  تحديد الوقت"
                setTextColor(Color.WHITE)
                setBackgroundColor(Color.rgb(35, 110, 75))
            }

            button.setOnClickListener {
                TimePickerDialog(
                    this,
                    { _, hour, minute ->
                        val time = String.format("%02d:%02d", hour, minute)
                        times[prayer] = time
                        button.text = "$prayer  -  $time"
                    },
                    5, 0, true
                ).show()
            }

            root.addView(
                button,
                LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ).apply {
                    setMargins(0, 12, 0, 12)
                }
            )
        }

        val note = TextView(this).apply {
            text = "منبّه الصلوات الخمس"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        root.addView(note)
        setContentView(root)
    }
}
