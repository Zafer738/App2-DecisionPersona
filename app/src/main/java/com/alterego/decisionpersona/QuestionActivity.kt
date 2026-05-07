package com.alterego.decisionpersona

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// quiz screen that shows all questions one by one and tracks the score
class QuestionActivity : AppCompatActivity() {

    // ui elements used across multiple functions
    private lateinit var questionText: TextView
    private lateinit var option1: Button
    private lateinit var option2: Button
    private lateinit var progressText: TextView

    // score counts how many times the user picked option 1
    private var score = 0

    // index tracks which question the user is currently on
    private var index = 0

    // full list of questions each paired with two answer options
    private val questions = listOf(
        "You see a locked door. What do you do?" to Pair("Break it", "Walk away"),
        "You must choose fast. What matters?" to Pair("Logic", "Gut feeling"),
        "In chaos, you..." to Pair("Take control", "Observe silently"),
        "A risky opportunity appears. You..." to Pair("Take it", "Avoid it"),
        "You trust decisions based on..." to Pair("Data", "Emotion"),
        "Someone challenges you. You..." to Pair("Confront", "Withdraw"),
        "Your plan fails. You..." to Pair("Adapt quickly", "Reflect first"),
        "In a group, you are..." to Pair("Leader", "Observer"),
        "You prefer decisions that are..." to Pair("Fast", "Careful"),
        "When unsure, you..." to Pair("Act anyway", "Wait longer"),
        "You value..." to Pair("Efficiency", "Accuracy"),
        "Pressure makes you..." to Pair("Focused", "Overthink"),
        "You rely on..." to Pair("Experience", "Instinct"),
        "In conflict, you..." to Pair("Resolve quickly", "Delay response"),
        "You decide best when..." to Pair("Alone", "With others")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question)

        // link all ui elements from the layout
        progressText = findViewById(R.id.progressText)
        questionText = findViewById(R.id.questionText)
        option1 = findViewById(R.id.option1)
        option2 = findViewById(R.id.option2)

        // show the first question when the screen opens
        loadQuestion()

        // option 1 adds a point to the score then moves to the next question
        option1.setOnClickListener {
            animateClick(option1)
            score++
            next()
        }

        // option 2 does not add a point and moves to the next question
        option2.setOnClickListener {
            animateClick(option2)
            next()
        }
    }

    // loads the current question and answer options into the ui with a fade in effect
    private fun loadQuestion() {
        val q = questions[index]

        // hide everything before fading in so it feels smooth
        questionText.alpha = 0f
        option1.alpha = 0f
        option2.alpha = 0f

        questionText.text = q.first
        option1.text = q.second.first
        option2.text = q.second.second

        // update the progress counter at the top
        progressText.text = "Question ${index + 1}/${questions.size}"

        // fade everything back in
        questionText.animate().alpha(1f).setDuration(300).start()
        option1.animate().alpha(1f).setDuration(300).start()
        option2.animate().alpha(1f).setDuration(300).start()
    }

    // moves to the next question or goes to the result screen if all questions are done
    private fun next() {
        index++
        if (index < questions.size) {
            loadQuestion()
        } else {
            // all questions answered so pass the score to the result screen
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("score", score)
            startActivity(intent)
            finish()
        }
    }

    // plays a small shrink and grow animation when the user taps a button
    private fun animateClick(view: Button) {
        view.animate()
            .scaleX(0.9f)
            .scaleY(0.9f)
            .setDuration(100)
            .withEndAction {
                view.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(100)
                    .start()
            }
            .start()
    }
}