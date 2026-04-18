package com.example.na_midterm

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class NaFragmentResult : Fragment(R.layout.fragment_na_result) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val salary = arguments?.getDouble("salary")
        val rent = arguments?.getDouble("rent")
        val food = arguments?.getDouble("food")

        val tvSalary = view.findViewById<TextView>(R.id.na_tv_salary)
        val tvRent = view.findViewById<TextView>(R.id.na_tv_rent)
        val tvFood = view.findViewById<TextView>(R.id.na_tv_food)

        tvSalary.text = "Salary: $salary"
        tvRent.text = "Rent: $rent"
        tvFood.text = "Food: $food"

        val remaining = arguments?.getDouble("remaining") ?: 0.0
        val percent = arguments?.getInt("percent") ?: 0
        val name = arguments?.getString("name")
        val surname = arguments?.getString("surname")
        val birthYear = arguments?.getInt("birthYear")

        val tvResult = view.findViewById<TextView>(R.id.na_tv_result)
        val tvIdentity = view.findViewById<TextView>(R.id.na_tv_identity)

        tvResult.text = "Remaining: $remaining\nSavings: $percent%"
        if (remaining < 0) {
            tvResult.setTextColor(resources.getColor(android.R.color.holo_red_dark))
        } else {
            tvResult.setTextColor(resources.getColor(android.R.color.holo_green_dark))
        }
        tvIdentity.text = "$name $surname, ${birthYear}"
    }
}