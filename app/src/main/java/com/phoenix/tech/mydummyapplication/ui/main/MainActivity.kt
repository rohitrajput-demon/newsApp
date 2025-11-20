package com.phoenix.tech.mydummyapplication.ui.main

import android.content.Intent
import android.os.Bundle

import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.phoenix.tech.mydummyapplication.ui.detail.DetailActivity
import com.phoenix.tech.mydummyapplication.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint
import com.phoenix.tech.mydummyapplication.util.collectWhenStarted

@AndroidEntryPoint
class MainActivity : AppCompatActivity(), NewsAdapter.OnItemClickListener {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: NewsViewModel by viewModels()
    private lateinit var adapter: NewsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecycler()
        setupObservers()

        binding.swipeRefresh.setOnRefreshListener {
            viewModel.fetchArticles()
        }
    }

    private fun setupRecycler() {
        adapter = NewsAdapter(this)
        binding.recycler.layoutManager = LinearLayoutManager(this)
        binding.recycler.adapter = adapter
    }

    private fun setupObservers() {
        collectWhenStarted(viewModel.uiState) { state ->

            binding.progress.visibility =
                if (state.isLoading && !binding.swipeRefresh.isRefreshing)
                    View.VISIBLE else View.GONE

            binding.swipeRefresh.isRefreshing = state.isLoading

            if (state.error != null) {
                binding.errorText.visibility = View.VISIBLE
                binding.errorText.text = state.error
                Toast.makeText(this, state.error, Toast.LENGTH_SHORT).show()
            } else {
                binding.errorText.visibility = View.GONE
            }

            adapter.submitList(state.articles)
        }
    }

    override fun onItemClick(url: String?) {
        if (!url.isNullOrEmpty()) {
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra(DetailActivity.Companion.EXTRA_URL, url)
            startActivity(intent)
        }
    }
}