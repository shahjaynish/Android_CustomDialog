package com.ext.customdialog

import android.app.Dialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.res.ResourcesCompat
import com.ext.customdialog.databinding.DialogCustomBinding

object CustomDialog {

    fun show(
        context: Context,
        title: String,
        message: String,

        icon: Int? = null,

        positiveText: String = "OK",
        negativeText: String = "Cancel",

        dialogBackgroundColor: Int? = null,

        titleFont: Int? = null,
        messageFont: Int? = null,

        onPositiveClick: (() -> Unit)? = null,
        onNegativeClick: (() -> Unit)? = null
    ) {

        val dialog = Dialog(context)
        val binding = DialogCustomBinding.inflate(LayoutInflater.from(context))

        dialog.setContentView(binding.root)
        dialog.setCancelable(true)

        // Transparent background for rounded corners
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        // Title & Message
        binding.tvTitle.text = title
        binding.tvMessage.text = message

        // Background Color
        dialogBackgroundColor?.let {
            binding.root.setCardBackgroundColor(it)
        }

        // Fonts
        titleFont?.let {
            binding.tvTitle.typeface = ResourcesCompat.getFont(context, it)
        }

        messageFont?.let {
            binding.tvMessage.typeface = ResourcesCompat.getFont(context, it)
        }

        // Icon Support
        icon?.let {
            binding.imgIcon.visibility = View.VISIBLE
            binding.imgIcon.setImageResource(it)
        }

        // Buttons
        binding.btnPositive.text = positiveText
        binding.btnNegative.text = negativeText

        binding.btnPositive.setOnClickListener {
            dialog.dismiss()
            onPositiveClick?.invoke()
        }

        binding.btnNegative.setOnClickListener {
            dialog.dismiss()
            onNegativeClick?.invoke()
        }

        // Show Dialog
        dialog.show()

        // ✅ Force Proper Width (MOST IMPORTANT FIX)
        dialog.window?.setLayout(
            (context.resources.displayMetrics.widthPixels * 0.85).toInt(),
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }
}
