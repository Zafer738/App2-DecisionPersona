package com.alterego.decisionpersona

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// result screen that shows the user their decision persona after the quiz
class ResultActivity : AppCompatActivity() {

    // data class that holds all the info for a single persona
    data class Persona(
        val title: String,
        val subtitle: String,
        val description: String,
        val traits: String,
        val matchStrength: Int
    )

    // returns the correct persona based on the total score from the quiz
    private fun getPersona(score: Int): Persona = when {

        // score 14 or above gets the decisive commander persona
        score >= 14 -> Persona(
            title = "THE DECISIVE COMMANDER",
            subtitle = "You act fast and lead with total confidence",
            description = "You are a natural-born leader who trusts your instincts above everything else. " +
                    "When others hesitate, you move forward without looking back. " +
                    "Your decisions are swift, bold, and rarely second-guessed — " +
                    "and people naturally follow your lead.",
            traits = "Confident  ·  Bold  ·  Action-Driven",
            matchStrength = 96
        )

        // score 11 to 13 gets the bold innovator persona
        score >= 11 -> Persona(
            title = "THE BOLD INNOVATOR",
            subtitle = "You challenge norms and embrace risk",
            description = "You see every decision as an opportunity for growth and disruption. " +
                    "You thrive under pressure and are drawn to unconventional paths that others avoid. " +
                    "Risk doesn't scare you — it fuels you. " +
                    "You often spot possibilities long before others even notice them.",
            traits = "Creative  ·  Risk-Taking  ·  Visionary",
            matchStrength = 89
        )

        // score 8 to 10 gets the balanced strategist persona
        score >= 8 -> Persona(
            title = "THE BALANCED STRATEGIST",
            subtitle = "You blend logic and intuition seamlessly",
            description = "You are the rare thinker who combines both head and heart in perfect measure. " +
                    "You weigh your options carefully but never get paralysed by them. " +
                    "Others trust your judgment because it balances reason with instinct — " +
                    "and it's rarely wrong.",
            traits = "Analytical  ·  Strategic  ·  Grounded",
            matchStrength = 83
        )

        // score 5 to 7 gets the careful planner persona
        score >= 5 -> Persona(
            title = "THE CAREFUL PLANNER",
            subtitle = "You think before you leap",
            description = "You firmly believe that a well-made decision is worth every extra moment it takes. " +
                    "You gather information, consider all possible outcomes, and avoid unnecessary risks. " +
                    "While others rush, you build a solid foundation — " +
                    "and your choices stand the test of time.",
            traits = "Methodical  ·  Patient  ·  Thorough",
            matchStrength = 77
        )

        // score 2 to 4 gets the empathetic thinker persona
        score >= 2 -> Persona(
            title = "THE EMPATHETIC THINKER",
            subtitle = "You lead with heart and awareness",
            description = "Your decisions are shaped by a deep awareness of how they affect others. " +
                    "You are highly attuned to emotions — both your own and those around you. " +
                    "You seek harmony and meaning in every choice, " +
                    "making you someone people genuinely trust and confide in.",
            traits = "Empathetic  ·  Intuitive  ·  Compassionate",
            matchStrength = 72
        )

        // score below 2 gets the deep reflector persona
        else -> Persona(
            title = "THE DEEP REFLECTOR",
            subtitle = "You process every decision at a profound level",
            description = "You have a rich inner world that quietly informs every choice you make. " +
                    "You take your time, honour your core values, and refuse to be rushed. " +
                    "Your decisions may take longer — but they are always authentic, " +
                    "deeply considered, and something you can stand behind fully.",
            traits = "Reflective  ·  Principled  ·  Mindful",
            matchStrength = 65
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        // get the score passed from the quiz screen and find the matching persona
        val score   = intent.getIntExtra("score", 0)
        val persona = getPersona(score)

        // link all ui elements from the layout
        val resultText       = findViewById<TextView>(R.id.resultText)
        val traitLine        = findViewById<TextView>(R.id.traitLine)
        val descriptionText  = findViewById<TextView>(R.id.descriptionText)
        val matchPercentText = findViewById<TextView>(R.id.matchPercentText)
        val matchProgress    = findViewById<ProgressBar>(R.id.matchProgress)
        val restartButton    = findViewById<Button>(R.id.restartButton)
        val homeButton       = findViewById<Button>(R.id.homeButton)

        // fill in all the ui elements with the persona data
        resultText.text        = persona.title
        traitLine.text         = persona.traits
        descriptionText.text   = persona.description
        matchPercentText.text  = "${persona.matchStrength}%"
        matchProgress.progress = persona.matchStrength

        // fade in the title traits and description one after the other
        listOf(resultText, traitLine, descriptionText).forEachIndexed { i, view ->
            view.alpha = 0f
            view.animate()
                .alpha(1f)
                .setDuration(600)
                .setStartDelay((i * 200).toLong())
                .start()
        }

        // restart button clears the stack and takes the user back to the quiz
        restartButton.setOnClickListener {
            startActivity(
                Intent(this, QuestionActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                }
            )
        }

        // home button brings the user back to the main screen without recreating it
        homeButton.setOnClickListener {
            startActivity(
                Intent(this, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                }
            )
        }

        // save the result to shared preferences so it can be viewed later from the home screen
        getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
            .edit()
            .putString("last_result", "${persona.title}\n\n${persona.description}")
            .putString("last_traits", persona.traits)
            .putInt("last_score", score)
            .putInt("last_match", persona.matchStrength)
            .apply()
    }
}