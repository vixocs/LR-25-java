package com.example.a25_rpmy

import android.widget.Space

sealed class SealedScreens(val route: String) {
    object Main: SealedScreens(route = "main")
    object PizzaMenu: SealedScreens(route = "pizza-menu")
    object PastaMenu: SealedScreens(route = "pasta-menu")

    object Order: SealedScreens(route = "order")
    object EstablishmentMenu: SealedScreens(route = "establishment-menu")

    object PizzaDetails: SealedScreens(route = "pizza-details/{name}/{description}"){
        fun createRoute(name:String, description: String) = "pizza-details/$name/$description"
    }
    object PastaDetails: SealedScreens(route = "pasta-details/{name}/{description}"){
        fun createRoute(name:String, description: String) = "pasta-details/$name/$description"
    }
    object EstablishmentDetails: SealedScreens(route = "establishment-details/{name}/{space}/{timeWork}"){
        fun createRoute(name:String, space: String, timeWork: String) = "establishment-details/$name/$space/$timeWork"
    }
}