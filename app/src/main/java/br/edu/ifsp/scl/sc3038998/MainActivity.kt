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

    private fun handleButtonClick(value: String): Unit {

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        with(amb) {
            setContentView(root)

            keys = listOf(button0, button1, button2, button3, button4, button5, button6, button7, button8, button9, buttonPlus, buttonMinus, buttonMultiply, buttonDivide)

            for (key: Button in keys) {
                key.setOnClickListener { handleButtonClick(key.text.toString()) }
            }


        }
    }
}