package com.example.na_midterm

class FinanceManager {
    fun calculateRemaining(model: FinanceModel): Double {
        return model.salary - (model.rent + model.food)
    }
    fun calculateSavingsPercent(model: FinanceModel): Int {
        return model.surname.length + model.birthMonth
    }
}