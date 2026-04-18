package com.example.na_midterm
import com.example.na_midterm.NaFragmentResult
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.Button
import android.widget.EditText


class NaFirstFragment : Fragment(R.layout.fragment_na_first) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val salaryEt = view.findViewById<EditText>(R.id.na_edit_salary)
        val rentEt = view.findViewById<EditText>(R.id.na_edit_rent)
        val foodEt = view.findViewById<EditText>(R.id.na_edit_food)
        val button = view.findViewById<Button>(R.id.na_button_calculate)

        val nameEt = view.findViewById<EditText>(R.id.na_edit_name)
        val surnameEt = view.findViewById<EditText>(R.id.na_edit_surname)
        val yearEt = view.findViewById<EditText>(R.id.na_edit_year)
        button.setOnClickListener {
            val birthYear = yearEt.text.toString().toInt()
            val salary = salaryEt.text.toString().toDouble()
            val rent = rentEt.text.toString().toDouble()
            val food = foodEt.text.toString().toDouble()

            val manager = FinanceManager()
            val model = FinanceModel(
                salary = salary,
                rent = rent,
                food = food,
                name = "Nana",
                surname = "Alavidze",
                birthMonth = 12
            )
            val remaining = manager.calculateRemaining(model)
            val percent = manager.calculateSavingsPercent(model)
            val bundle = Bundle().apply {
                putDouble("salary", salary)
                putDouble("rent", rent)
                putDouble("food", food)

                putDouble("remaining", remaining)
                putInt("percent", percent)

                putString("name", model.name)
                putString("surname", model.surname)
                putInt("birthYear", birthYear.toString().toInt())
            }

            val resultFragment = NaFragmentResult()
            resultFragment.arguments = bundle
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, resultFragment)
                .addToBackStack(null)
                .commit()
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, resultFragment)
                .addToBackStack(null)
                .commit()
        }
    }
}

