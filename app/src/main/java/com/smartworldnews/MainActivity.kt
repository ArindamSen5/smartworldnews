package com.smartworldnews

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.smartworldnews.databinding.ActivityMainBinding
import kotlinx.coroutines.*
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.http.GET
import retrofit2.http.Query
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.interstitial.InterstitialAd

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val scope = CoroutineScope(Dispatchers.Main + Job())

    // Default backend URL (emulator localhost). Replace with your backend URL before release.
    private val BASE_URL = "http://10.0.2.2:8080/"

    interface Api {
        @GET("api/news")
        suspend fun getNews(@Query("q") q: String? = null, @Query("pageSize") pageSize: Int = 10): NewsResponse
    }

    data class NewsResponse(val success: Boolean, val articles: List<Article>)
    data class Article(val title: String?, val summary: String?, val source: String?, val url: String?, val publishedAt: String?)

    private lateinit var api: Api
    private lateinit var adapter: NewsAdapter

    // Ad placeholders
    private var interstitial: InterstitialAd? = null
    private lateinit var billingManager: BillingManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        MobileAds.initialize(this) {}

        val logging = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BASIC }
        val client = OkHttpClient.Builder().addInterceptor(logging).build()
        api = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
            .create(Api::class.java)

        adapter = NewsAdapter { article ->
            article.url?.let { openUrl(it) }
        }

        binding.recycler.layoutManager = LinearLayoutManager(this)
        binding.recycler.adapter = adapter

        binding.swiperefresh.setOnRefreshListener { loadNews() }
        billingManager = BillingManager(this)

        // Show banner only if not subscribed
        if (!billingManager.isSubscribed()) {
            val adView: AdView = AdView(this)
            adView.adUnitId = "ca-app-pub-3940256099942544/6300978111" // test banner
            val adRequest = AdRequest.Builder().build()
            adView.loadAd(adRequest)
        }

        loadNews()
    }

    private fun openUrl(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }

    private fun loadNews() {
        binding.swiperefresh.isRefreshing = true
        scope.launch {
            try {
                val resp = withContext(Dispatchers.IO) { api.getNews(null, 15) }
                adapter.submitList(resp.articles)
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                binding.swiperefresh.isRefreshing = false
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        scope.cancel()
    }
}
