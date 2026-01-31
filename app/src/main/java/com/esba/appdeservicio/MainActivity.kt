package com.esba.appdeservicio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.esba.appdeservicio.HamsterCare.data.datasources.Kreb.remote.HamstersApi
import com.esba.appdeservicio.HamsterCare.data.repositori.HamstersRepositoryImpl
import com.esba.appdeservicio.HamsterCare.domain.usecases.GetHamstersUseCase
import com.esba.appdeservicio.HamsterCare.presentation.screens.HamstersScreen
import com.esba.appdeservicio.HamsterCare.presentation.viewmodels.HamstersViewModel
import com.esba.appdeservicio.HamsterCare.presentation.viewmodels.HamstersViewModelFactory
import com.esba.appdeservicio.HamsterCare.utils.Constants
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.Retrofit

class MainActivity : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)


            val retrofit = Retrofit.Builder()
                .baseUrl(Constants.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()


            val api = retrofit.create(HamstersApi::class.java)


            val repository = HamstersRepositoryImpl(api)


            val getHamstersUseCase = GetHamstersUseCase(repository)

            val factory = HamstersViewModelFactory(getHamstersUseCase)

            setContent {
                val viewModel: HamstersViewModel = viewModel(factory = factory)
                HamstersScreen(viewModel = viewModel)
            }
        }
    }
