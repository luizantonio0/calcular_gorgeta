package com.mobile.calcular_gorgeta

import android.annotation.SuppressLint
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import java.lang.NumberFormatException

class MainActivity : AppCompatActivity() {
    var total: Double = 0.0

    lateinit var editTextG10: EditText
    lateinit var editTextG15: EditText
    lateinit var editTextG20: EditText
    lateinit var editTextTG10: EditText
    lateinit var editTextTG15: EditText
    lateinit var editTextTG20: EditText
    lateinit var editTextPT: EditText
    lateinit var editTextPG: EditText


    lateinit var editTextPTD: EditText
    lateinit var editTextPGD: EditText
    lateinit var editTextSBView: TextView
    lateinit var editTextSBViewD: TextView
    lateinit var inputText: EditText
    var p: Double = 10.0

    fun gorgeta (valorPorcetagem: Double, total: Double): Double {
        return total * valorPorcetagem / 100
    }

    fun totalGorgeta (valorPorcetagem: Double, total: Double): Double {
        return total * (valorPorcetagem / 100 + 1)
    }

    @SuppressLint("DefaultLocale")
    fun alteraValores(total: Double){
        editTextG10.setText( String.format( "%.02f", gorgeta(10.0, total)))
        editTextG15.setText( String.format( "%.02f", gorgeta(15.0, total)))
        editTextG20.setText( String.format( "%.02f", gorgeta(20.0, total)))
        editTextTG10.setText( String.format( "%.02f", totalGorgeta(10.0, total)))
        editTextTG15.setText( String.format( "%.02f", totalGorgeta(15.0, total)))
        editTextTG20.setText( String.format( "%.02f", totalGorgeta(20.0, total)))
    }

    @SuppressLint("DefaultLocale")
    fun pAlteraValores(total: Double, valorPorcetagem: Double){
        editTextPG.setText( String.format( "%.02f", gorgeta(valorPorcetagem, total)))
        editTextPT.setText( String.format( "%.02f", totalGorgeta(valorPorcetagem, total)))
    }

    @SuppressLint("DefaultLocale")
    fun pAlteraValoresD(total: Double, valorPorcetagem: Double){
        editTextPGD.setText( String.format( "%.02f", gorgeta(valorPorcetagem, total)))
        editTextPTD.setText( String.format( "%.02f", totalGorgeta(valorPorcetagem, total)))
    }




    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val sb = findViewById<SeekBar>(R.id.seekBar)
        val sbd = findViewById<SeekBar>(R.id.seekBarD)

        editTextG10 = findViewById(R.id.gorgeta10)
        editTextG15 = findViewById(R.id.gorgeta15)
        editTextG20 = findViewById(R.id.gorgeta20)
        editTextTG10 = findViewById(R.id.total10)
        editTextTG15 = findViewById(R.id.total15)
        editTextTG20 = findViewById(R.id.total20)
        editTextPT = findViewById(R.id.pTotal)
        editTextPG = findViewById(R.id.pGorgeta)
        editTextPTD = findViewById(R.id.pTotalD)
        editTextPGD = findViewById(R.id.pGorgetaD)
        editTextSBView = findViewById(R.id.sbValue)
        editTextSBViewD = findViewById(R.id.sbValueD)
        inputText = findViewById(R.id.inputValue)

        inputText.addTextChangedListener(listenerText)

        sb?.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                editTextSBView.setText(progress.toString() + "%")

                p = progress.toDouble()

                pAlteraValores(total, p)
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
            }
        })

        sbd?.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                editTextSBViewD.setText(progress.toString())

                pAlteraValoresD(total/progress, p)
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
            }
        })
    }

    private val listenerText = object: TextWatcher
    {
        override fun afterTextChanged(s: Editable?) {

        }

        override fun beforeTextChanged(
            s: CharSequence?,
            start: Int,
            count: Int,
            after: Int
        ) {

        }

        override fun onTextChanged(
            s: CharSequence?,
            start: Int,
            before: Int,
            count: Int
        ) {
            try {
                total = s.toString().toDouble()
                alteraValores(total)
            } catch (e: NumberFormatException){
                alteraValores(0.0)
            }
        }

    }
}