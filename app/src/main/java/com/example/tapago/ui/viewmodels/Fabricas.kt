package com.example.tapago.ui.viewmodels

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.example.tapago.AppContainer
import com.example.tapago.TaPagoApp

@Composable
fun rememberContainer(): AppContainer =
    (LocalContext.current.applicationContext as TaPagoApp).container