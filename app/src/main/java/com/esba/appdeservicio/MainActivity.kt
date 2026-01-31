package com.esba.appdeservicio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.esba.appdeservicio.HamsterCare.data.datasources.Kreb.remote.HamstersApi
import com.esba.appdeservicio.HamsterCare.data.repositori.HamstersRepositoryImpl
import com.esba.appdeservicio.HamsterCare.domain.usecases.GetHamstersUseCase
import com.esba.appdeservicio.HamsterCare.presentation.screens.HamstersScreen
import com.esba.appdeservicio.HamsterCare.presentation.viewmodels.HamstersViewModel
import com.esba.appdeservicio.HamsterCare.presentation.viewmodels.HamstersViewModelFactory
import com.esba.appdeservicio.HamsterCare.utils.Constants
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val client = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("X-Api-Key", Constants.API_KEY)
                    .build()
                chain.proceed(request)
            }
            .build()

        // 🌐 Retrofit correcto
        val retrofit = Retrofit.Builder()
            .baseUrl(Constants.BASE_URL) // https://api.api-ninjas.com/
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(HamstersApi::class.java)
        val repository = HamstersRepositoryImpl(api)
        val getHamstersUseCase = GetHamstersUseCase(repository)
        val factory = HamstersViewModelFactory(getHamstersUseCase)

        setContent {
            MaterialTheme {
                val viewModel: HamstersViewModel = viewModel(factory = factory)
                HamstersScreen(viewModel = viewModel)
            }
        }
    }
}



