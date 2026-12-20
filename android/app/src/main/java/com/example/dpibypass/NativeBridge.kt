package com.example.dpibypass

object NativeBridge {
    init {
        System.loadLibrary("dpi_bypass")
    }

    external fun startEngine(tunFd: Int): Int
    external fun stopEngine()
}
