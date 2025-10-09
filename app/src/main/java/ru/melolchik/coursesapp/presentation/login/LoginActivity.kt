package ru.melolchik.coursesapp.presentation.login

import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.SpannableString
import android.text.Spanned
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.ViewModelProvider
import ru.melolchik.coursesapp.R
import ru.melolchik.coursesapp.databinding.ActivityLoginBinding


class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    private lateinit var viewModel: LoginViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(this.layoutInflater)
        setContentView(binding.root)
        viewModel = ViewModelProvider(this)[LoginViewModel::class.java]
        observeDataValidationState()
        initEmailField()
        initPasswordField()
        initSignUpClickableText()
        initForgotPasswordClickableText()

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun observeDataValidationState() {
        viewModel.dataValidationState.observe(this) {
            Log.d("LoginActivity", "observeDataValidationState = $it")
            binding.loginButton.isEnabled = it
        }
    }

    private fun initEmailField() {
        val editText = binding.emailEditText;
        editText.filters = arrayOf(EmailFormatInputFilter())
        editText.addTextChangedListener { text: Editable? ->
            viewModel.email = text.toString()
        }
    }

    private fun initPasswordField() {
        val editText = binding.passwordEditText;
        editText.addTextChangedListener { text: Editable? ->
            viewModel.password = text.toString()
        }
    }

    private fun initSignUpClickableText() {
        val fullText = getString(R.string.text_no_account)
        val ss = SpannableString(fullText)
        val clickableSpan: ClickableSpan = object : ClickableSpan() {
            override fun onClick(textView: View) {
                Toast.makeText(
                    this@LoginActivity,
                    "SignUp",
                    Toast.LENGTH_SHORT
                ).show()
            }

            override fun updateDrawState(ds: TextPaint) {
                super.updateDrawState(ds)
                ds.isUnderlineText = false
            }
        }
        val linkString = getString(R.string.text_registration)
        val length = linkString.length
        ss.setSpan(
            clickableSpan,
            fullText.length - 1 - length,
            fullText.length,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        binding.accountRegistrationTextView.text = ss
        binding.accountRegistrationTextView.movementMethod = LinkMovementMethod.getInstance()
        binding.accountRegistrationTextView.highlightColor = Color.TRANSPARENT
    }

    private fun initForgotPasswordClickableText() {
        val fullText = getString(R.string.text_forgot_password)
        val ss = SpannableString(fullText)
        val clickableSpan: ClickableSpan = object : ClickableSpan() {
            override fun onClick(textView: View) {
                Toast.makeText(
                    this@LoginActivity,
                    fullText,
                    Toast.LENGTH_SHORT
                ).show()
            }

            override fun updateDrawState(ds: TextPaint) {
                super.updateDrawState(ds)
                ds.isUnderlineText = false
            }
        }

        ss.setSpan(
            clickableSpan,
            1,
            fullText.length,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        binding.forgotTextView.text = ss
        binding.forgotTextView.movementMethod = LinkMovementMethod.getInstance()
        binding.forgotTextView.highlightColor = Color.TRANSPARENT
    }
}