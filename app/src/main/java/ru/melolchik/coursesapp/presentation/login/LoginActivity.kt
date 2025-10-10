package ru.melolchik.coursesapp.presentation.login

import android.content.Intent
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
import dagger.Component
import ru.melolchik.coursesapp.R
import ru.melolchik.coursesapp.databinding.ActivityLoginBinding
import ru.melolchik.coursesapp.presentation.CoursesApplication
import ru.melolchik.coursesapp.presentation.ViewModelFactory
import ru.melolchik.coursesapp.presentation.main.MainActivity
import javax.inject.Inject


class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    @Inject
    lateinit var viewModelFactory : ViewModelFactory

    private val daggerComponent by lazy {
        (application as CoursesApplication).daggerComponent
    }

    private val viewModel by lazy {
        ViewModelProvider(this,viewModelFactory)[LoginViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(this.layoutInflater)
        setContentView(binding.root)
        daggerComponent.inject(this)
        observeData()
        initEmailField()
        initPasswordField()
        initSignUpClickableText()
        initForgotPasswordClickableText()
        initLoginButton()
        initVkButton()
        initOkButton()

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun observeData() {
        viewModel.dataValidationState.observe(this) {
            Log.d("LoginActivity", "observeDataValidationState = $it")
            binding.loginButton.isEnabled = it
        }

        viewModel.shouldOpenMainScreen.observe(this){
            this@LoginActivity.startActivity(Intent(this@LoginActivity, MainActivity::class.java))
            this@LoginActivity.finish()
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

    private fun initLoginButton(){
        binding.loginButton.setOnClickListener {
            viewModel.clickOnLoginButton(this@LoginActivity)
        }
    }

    private fun initVkButton(){
        binding.vkButton.setOnClickListener {
            viewModel.openVkLink(this@LoginActivity)
        }
    }

    private fun initOkButton(){
        binding.okButton.setOnClickListener {
            viewModel.openOkLink(this@LoginActivity)
        }
    }

    private fun initSignUpClickableText() {
        val fullText = getString(R.string.text_no_account)
        val ss = SpannableString(fullText)
        val signUpText = getString(R.string.text_registration)
        val length = signUpText.length
        val clickableSpan: ClickableSpan = object : ClickableSpan() {
            override fun onClick(textView: View) {
                Toast.makeText(
                    this@LoginActivity,
                    signUpText,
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