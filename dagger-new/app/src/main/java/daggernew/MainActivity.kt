package daggernew

import android.os.Bundle
import com.daggernew.R
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {
    private lateinit var viewModel: CounterViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewModel = ViewModelProvider(this).get(CounterViewModel::class.java)

        val counterText = findViewById<TextView>(R.id.counterText)
        val button = findViewById<Button>(R.id.incrementButton)

        viewModel.count.observe(this) { value ->
            counterText.text = value.toString()
        }

        button.setOnClickListener {
            viewModel.increment()
        }
    }
}