package com.example.atry

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.agecalculator.R
import java.time.LocalDate
import java.time.Period
import java.util.Calendar

class email : AppCompatActivity() {
    private lateinit var textviwe:TextView
    private lateinit var textview2:TextView
    private lateinit var button: Button
    private lateinit var  resultTextView:TextView
    private lateinit var resultText:TextView
    private var selectedDate1: LocalDate? = null
    private var selectedDate2: LocalDate? = null
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        textviwe=findViewById(R.id.text_date)
        button=findViewById(R.id.done_button)
        textview2=findViewById(R.id.text_date2)
        resultText=findViewById(R.id.show_result)
        resultTextView=findViewById(R.id.text_result)
        textviwe.setOnClickListener {
            val date = Calendar.getInstance()
            val year = date.get(Calendar.YEAR)
            val month = date.get(Calendar.MONTH)
            val day = date.get(Calendar.DAY_OF_MONTH)
            val datePickerDialog = DatePickerDialog(
                this,
                { view, year, monthOfYear, dayOfMonth ->

                    textviwe.text =
                        (dayOfMonth.toString() + "/" + (monthOfYear +1) + "/" + year)
                    selectedDate1=LocalDate.of(year,monthOfYear + 1,dayOfMonth)
                },

                year,
                month,
                day
            )

            datePickerDialog.show()
        }
        textview2.setOnClickListener {
            val date2 = Calendar.getInstance()
            val year = date2.get(Calendar.YEAR)
            val month = date2.get(Calendar.MONTH)
            val day = date2.get(Calendar.DAY_OF_MONTH)
            val datePickerDialog = DatePickerDialog(
                this,
                { view, year, monthOfYear, dayOfMonth ->

                    textview2.text =
                        (dayOfMonth.toString() + "/" + (monthOfYear +1) + "/" + year)
                    selectedDate2=LocalDate.of(year,monthOfYear + 1,dayOfMonth)
                },

                year,
                month,
                day
            )

            datePickerDialog.show()
        }
        button.setOnClickListener {
            if (selectedDate1 != null && selectedDate2 != null) {
                if (selectedDate1!!.isAfter(selectedDate2!!) ){
                    val age = calculateAge(selectedDate1!!, selectedDate2!!)
                    resultText.text="${age.years} YEAR | ${age.months} MONTHS | ${age.days} DAYS"
                    Toast.makeText(this,"Bhai Piada tw kr ly phly", Toast.LENGTH_SHORT).show()
                }
                val age = calculateAge(selectedDate1!!, selectedDate2!!)
                resultText.text="${age.years} YEAR | ${age.months} MONTHS | ${age.days} DAYS"

            }
            else {
                Toast.makeText(this,"Please Select Both Dates", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
private fun calculateAge(startDate: LocalDate, endDate: LocalDate): Period {
    return Period.between(startDate, endDate)

}


