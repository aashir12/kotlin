package com.example

import dagger.BindsInstance
import dagger.Component

@Component
interface AppComponent {

    fun getStudent(): Student
    fun getAddress(): Address

    @Component.Factory
    interface Factory{
        fun create(
            @BindsInstance name:String
        ): AppComponent
    }

}