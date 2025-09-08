package valdez.francisco.asignacion4_calculadoraimc_valdez

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val weight= findViewById(R.id.weight) as EditText
        val height= findViewById(R.id.height) as EditText
        val bmi= findViewById(R.id.bmi) as TextView
        val range= findViewById(R.id.range) as TextView

        val btnCalculate:Button = findViewById(R.id.btnCalculate)

        btnCalculate.setOnClickListener {
            val weightVal = weight.text.toString().toFloatOrNull()
            val heightVal = height.text.toString().toFloatOrNull()

            if (weightVal != null && heightVal != null && heightVal > 0){
                val bmiCalculate = weightVal / (heightVal * heightVal)

                when{
                    bmiCalculate < 18.5 -> {
                        range.text = "low weight"
                        range.setBackgroundResource(R.color.colorGreenish)
                    }
                    bmiCalculate < 24.9 -> {
                        range.text ="Normal"
                        range.setBackgroundResource(R.color.colorLightGreenish)
                    }
                    bmiCalculate < 29.9 -> {
                        range.text = "Overweight"
                        range.setBackgroundResource(R.color.colorYellowish)
                    }
                    bmiCalculate < 34.9 -> {
                        range.text = "Obesity grade 1"
                        range.setBackgroundResource(R.color.colorOrangeYellowish)
                    }
                    bmiCalculate < 39.9 -> {
                        range.text = "Obesity grade 2"
                        range.setBackgroundResource(R.color.colorOrangeish)
                    }
                    bmiCalculate > 40   -> {
                        range.text = "Obesity grade 3"
                        range.setBackgroundResource(R.color.colorRedish)
                    }
                    else -> "hola"
                }
                bmi.text = bmiCalculate.toString()
            } else {
                bmi.text = "Invalid values"
                range.text = ""
            }
        }
    }
}

