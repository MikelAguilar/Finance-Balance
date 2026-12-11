package com.miguelaguilar.financebalance.di.retrofit

interface IdempotencyStore {
    fun getOrCreate(signature : String) : String
    
    fun remove(signature : String)
}