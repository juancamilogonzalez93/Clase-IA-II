package com.example.myfirstapp

open class Phone(var isScreenLightOn: Boolean = false) {
    open fun switchOn() {
        isScreenLightOn = true
    }

    fun switchOff() {
        isScreenLightOn = false
    }

    fun checkPhoneScreenLight() {
        val phoneScreenLight = if (isScreenLightOn) "on" else "off"
        println("The phone screen's light is $phoneScreenLight.")
    }
}

class FoldablePhone(var isFolded: Boolean = true) : Phone() {
    
    override fun switchOn() {
        if (!isFolded) {
            isScreenLightOn = true
        } else {
            println("No se puede encender la pantalla porque el teléfono está plegado.")
        }
    }

    fun fold() {
        isFolded = true
    }

    fun unfold() {
        isFolded = false
    }
}

fun main() {
    val phone = FoldablePhone()

    println("--- Intento 1: Teléfono plegado ---")
    phone.checkPhoneScreenLight()
    phone.switchOn()
    phone.checkPhoneScreenLight()

    println("\n--- Intento 2: Teléfono desplegado ---")
    phone.unfold()
    phone.switchOn()
    phone.checkPhoneScreenLight()
    
    println("\n--- Intento 3: Apagar y plegar ---")
    phone.switchOff()
    phone.fold()
    phone.checkPhoneScreenLight()
}
