package com.kawsar.aitrader

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : Activity() {
    private var selectedImage: Uri? = null
    private lateinit var imageStatus: TextView
    private lateinit var market: Spinner
    private lateinit var symbol: EditText
    private lateinit var timeframe: Spinner

    private val imagePicker = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        selectedImage = uri
        imageStatus.text = if (uri != null) "Screenshot selected: ready for AI connection" else "No screenshot selected"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(16,24,39)
        window.navigationBarColor = Color.rgb(16,24,39)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 26, 22, 24)
            setBackgroundColor(Color.rgb(12,18,30))
        }

        fun text(value: String, size: Float, color: Int = Color.WHITE, bold: Boolean = false): TextView {
            return TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
                setPadding(0, 10, 0, 10)
            }
        }
        fun addLabel(value: String) { root.addView(text(value, 15f, Color.LTGRAY, true)) }
        fun addSpace(h: Int = 8) { root.addView(Space(this), LinearLayout.LayoutParams(1, h)) }

        root.addView(text("KAWSAR AI TRADER", 24f, Color.WHITE, true))
        root.addView(text("Smart Trading Assistant • Demo build", 13f, Color.rgb(170,185,205)))
        addSpace(14)
        root.addView(text("Market", 16f, Color.WHITE, true))
        market = Spinner(this)
        market.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item,
            listOf("Forex", "Crypto", "Stocks", "Indices"))
        root.addView(market)

        addLabel("Trading symbol")
        symbol = EditText(this).apply {
            setSingleLine(true)
            hint = "Example: EUR/USD or BTC/USDT"
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            setBackgroundColor(Color.rgb(31,41,55))
            setPadding(14, 8, 14, 8)
            setText("EUR/USD")
        }
        root.addView(symbol, LinearLayout.LayoutParams(-1, 54))

        addLabel("Timeframe")
        timeframe = Spinner(this)
        timeframe.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item,
            listOf("1 Minute", "5 Minutes", "15 Minutes", "1 Hour", "4 Hours", "1 Day"))
        root.addView(timeframe)

        addSpace(14)
        val analyze = Button(this).apply {
            text = "ANALYZE MARKET"
            setOnClickListener {
                AlertDialog.Builder(this@MainActivity)
                    .setTitle("Analysis not connected")
                    .setMessage("This starter app does not yet have a live market-data feed or AI analysis service. No real BUY/SELL signal is being generated.")
                    .setPositiveButton("OK", null).show()
            }
        }
        root.addView(analyze, LinearLayout.LayoutParams(-1, 52))

        val screenshot = Button(this).apply {
            text = "SELECT CHART SCREENSHOT"
            setOnClickListener { imagePicker.launch("image/*") }
        }
        root.addView(screenshot, LinearLayout.LayoutParams(-1, 52))
        imageStatus = text("No screenshot selected", 13f, Color.rgb(170,185,205))
        root.addView(imageStatus)

        addSpace(12)
        val panel = TextView(this).apply {
            text = "SIGNAL PANEL\n\nBUY / SELL: Waiting for data connection\nEntry: —\nStop Loss: —\nTake Profit: —\nTrend: —\n\nDemo only — not financial advice."
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(18, 18, 18, 18)
            setBackgroundColor(Color.rgb(31,41,55))
        }
        root.addView(panel, LinearLayout.LayoutParams(-1, ViewGroup.LayoutParams.WRAP_CONTENT))
        addSpace(10)
        root.addView(text("Next step: connect a licensed market-data API and an AI vision/analysis backend. Keep API keys on a secure server, never inside the app.", 12f, Color.rgb(170,185,205)))

        val scroll = ScrollView(this)
        scroll.addView(root)
        setContentView(scroll)
    }
}
