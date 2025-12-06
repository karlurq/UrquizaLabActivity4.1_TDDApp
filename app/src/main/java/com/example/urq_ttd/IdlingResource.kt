package com.example.urq_ttd

interface IdlingResource {
    fun increment()
    fun decrement()
}

class DefaultIdlingResource : IdlingResource {
    override fun increment() { }
    override fun decrement() { }
}
