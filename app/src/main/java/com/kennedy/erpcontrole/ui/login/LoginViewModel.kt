package com.kennedy.erpcontrole.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kennedy.erpcontrole.data.LoginRepository
import com.kennedy.erpcontrole.data.Result

import com.kennedy.erpcontrole.R
import kotlinx.coroutines.launch

class LoginViewModel(private val loginRepository: LoginRepository) : ViewModel() {

    private val _loginForm = MutableLiveData<LoginFormState>()
    val loginFormState: LiveData<LoginFormState> = _loginForm

    private val _loginResult = MutableLiveData<LoginResult>()
    val loginResult: LiveData<LoginResult> = _loginResult

    fun login(username: String, password: String) {
       viewModelScope.launch {
           try {
               val loginResponse = loginRepository.login(username, password)
                println(loginResponse)
               if (loginResponse is Result.Success) {
                   _loginResult.value =
                       LoginResult(success = LoggedInUserView(accessToken = loginResponse.data.accessToken))
               }
           } catch (e: Exception) {
               _loginResult.value = LoginResult(error = e.message?.toIntOrNull() ?: R.string.login_failed)
           }
       }
    }

    fun loginDataChanged(username: String, password: String) {
        if (!isUserNameValid(username)) {
            _loginForm.value = LoginFormState(usernameError = R.string.invalid_username)
        } else if (!isPasswordValid(password)) {
            _loginForm.value = LoginFormState(passwordError = R.string.invalid_password)
        } else {
            _loginForm.value = LoginFormState(isDataValid = true)
        }
    }

    // A placeholder username validation check
    private fun isUserNameValid(username: String): Boolean {
        return username.isNotBlank()
    }

    // A placeholder password validation check
    private fun isPasswordValid(password: String): Boolean {
        return password.length >= 8 &&
                password.contains(Regex("[A-Z]")) &&
                password.contains(Regex("[a-z]")) &&
                password.contains(Regex("[0-9]")) &&
                password.contains(Regex("[!@#\$%^&*(),.?\":{}|<>]"))
    }
}