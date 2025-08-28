package br.edu.ifsp.scl.sc3038998

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.ifsp.scl.sc3038998.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val amb: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    private var currInput: String = "";
    private var prevInput: String = "";
    private var operator: String? = null;

    private lateinit var keys: List<Button>

    private fun updateDisplay(value: String) {
        amb.display.text = value.ifBlank { "0" }
    }
    private fun handleButtonClick(key: Button) {
        val tag: String = key.tag.toString()
        val value: String = key.text.toString()

        when (tag) {
            "operator" -> handleOperator(value)
            "decimal" -> addDecimal()
            "clear" -> clearDisplay()
            "backspace" -> undoDigit()
            "calculate" -> calculateResult()
            else -> addNumber(value)
        }
    }

    private fun handleOperator(op: String) {
        if (currInput.isBlank()) return

        operator = op
        prevInput = currInput
        currInput = ""
    }

    private fun addDecimal() {
        if (currInput.contains(".")) return

        currInput += "."
        updateDisplay(currInput)
    }

    private fun clearDisplay() {
        currInput = ""
        prevInput = ""
        operator = null
        updateDisplay("0")
    }

    private fun undoDigit() {
        currInput = currInput.dropLast(1)
        updateDisplay(currInput)
    }

    private fun calculateResult() {
        val finalCurr: Double? = currInput.toDoubleOrNull()
        val finalPrev: Double? = prevInput.toDoubleOrNull()

        if (finalCurr == null || finalPrev == null || operator == null) return

        var result: Double

        when (operator) {
            getString(R.string.plus) -> result = finalPrev + finalCurr
            getString(R.string.minus) -> result = finalPrev - finalCurr
            getString(R.string.multiply) -> result = finalPrev * finalCurr
            else -> {
                if (finalCurr == 0.0) {
                    updateDisplay("Can't divide by zero!")
                    currInput = ""
                    prevInput = ""
                    operator = null
                    return
                }
                else result = finalPrev / finalCurr
            }
        }

        if (result > Int.MAX_VALUE || result < Int.MAX_VALUE) {
            updateDisplay("Limit exceeded!")
            currInput = ""
            prevInput = ""
            operator = null
            return
        }

        currInput = if (result % 1.0 == 0.0) result.toInt().toString() else result.toString()
        operator = null;
        prevInput = "";

        updateDisplay(currInput)
    }

    private fun addNumber(num: String) {
        if (currInput == "0") currInput = num
        else currInput += num

        updateDisplay(currInput)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        with(amb) {
            setContentView(root)

            keys = listOf(button0, button1, button2, button3, button4, button5, button6, button7, button8, button9, operatorPlus, operatorMinus, operatorMultiply, operatorDivide, decimal, calculate, clear, backspace)

            for (key: Button in keys) {
                key.setOnClickListener { handleButtonClick(it as Button) }
            }
        }
    }
}