package com.ext.android_customdialog

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ext.customdialog.CustomDialog

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnShow = findViewById<Button>(R.id.btnShowDialog)

        btnShow.setOnClickListener {

            CustomDialog.show(
                context = this,
                title = "Custom Font Dialog",
                message = "Now this looks branded 😄",


//                dialogBackgroundColor = Color.DKGRAY,
//                titleColor = Color.WHITE,
//                messageColor = Color.LTGRAY,
//
//                positiveButtonColor = Color.RED,
//                negativeButtonColor = Color.GRAY,

                positiveText = "Delete",
                negativeText = "Cancel",
                icon = android.R.drawable.ic_dialog_alert
            )

        }
    }
}