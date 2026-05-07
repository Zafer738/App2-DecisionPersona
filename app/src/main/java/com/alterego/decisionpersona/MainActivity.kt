package com.alterego.decisionpersona

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

// home screen of the app
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // link all three buttons from the layout
        val startButton = findViewById<Button>(R.id.startButton)
        val infoButton  = findViewById<Button>(R.id.infoButton)
        val prefsButton = findViewById<Button>(R.id.prefsButton)

        // start button takes the user to the quiz
        startButton.setOnClickListener {
            startActivity(Intent(this, QuestionActivity::class.java))
        }

        // info button opens the info dialog
        infoButton.setOnClickListener {
            showInfoDialog()
        }

        // last result button opens the last result dialog
        prefsButton.setOnClickListener {
            showLastResultDialog()
        }
    }

    // builds and shows the info dialog using the custom dialog layout
    private fun showInfoDialog() {
        val view = layoutInflater.inflate(R.layout.dialog_info, null)

        // create the dialog with a transparent background style
        val dialog = AlertDialog.Builder(this, R.style.TransparentDialog)
            .setView(view)
            .create()

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        // close button dismisses the dialog
        view.findViewById<Button>(R.id.closeInfoButton).setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }

    // builds and shows the last result dialog using saved data from shared preferences
    private fun showLastResultDialog() {

        // read the saved result data from shared preferences
        val prefs       = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        val lastResult  = prefs.getString("last_result", null)
        val lastTraits  = prefs.getString("last_traits", "")
        val lastMatch   = prefs.getInt("last_match", 0)

        val view = layoutInflater.inflate(R.layout.dialog_last_result, null)

        // create the dialog with a transparent background style
        val dialog = AlertDialog.Builder(this, R.style.TransparentDialog)
            .setView(view)
            .create()

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        // link all the text views and progress bar inside the dialog
        val personaTitle       = view.findViewById<TextView>(R.id.personaTitle)
        val personaTraits      = view.findViewById<TextView>(R.id.personaTraits)
        val personaDescription = view.findViewById<TextView>(R.id.personaDescription)
        val matchPercent       = view.findViewById<TextView>(R.id.matchPercent)
        val matchBar           = view.findViewById<ProgressBar>(R.id.matchBar)

        if (lastResult != null) {
            // last result is saved as title then description separated by two new lines
            val parts = lastResult.split("\n\n", limit = 2)

            // fill in the dialog with the saved persona data
            personaTitle.text       = parts.getOrNull(0) ?: ""
            personaDescription.text = parts.getOrNull(1) ?: ""
            personaTraits.text      = lastTraits
            matchPercent.text       = "$lastMatch%"
            matchBar.progress       = lastMatch
        } else {
            // no result saved yet so show a placeholder message
            personaTitle.text       = "No result yet"
            personaDescription.text = "Complete the quiz to see your decision persona here."
            personaTraits.text      = ""
            matchPercent.text       = ""
            matchBar.progress       = 0
        }

        // close button dismisses the dialog
        view.findViewById<Button>(R.id.closeResultButton).setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }
}