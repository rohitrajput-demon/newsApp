package com.phoenix.tech.mydummyapplication.ui.detail

import android.annotation.SuppressLint
import android.os.Bundle
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import com.phoenix.tech.mydummyapplication.databinding.ActivityDetailBinding


class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_URL = "extra_url"
    }

    private lateinit var binding: ActivityDetailBinding

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val url = intent.getStringExtra(EXTRA_URL)

        binding.webView.apply {
            // Keep navigation inside WebView
            webViewClient = WebViewClient()
            settings.javaScriptEnabled = true
        }

        if (!url.isNullOrBlank()) {
            binding.webView.loadUrl(url)
        }
    }

    override fun onBackPressed() {
        // Allow back navigation inside web history
        if (binding.webView.canGoBack()) {
            binding.webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}