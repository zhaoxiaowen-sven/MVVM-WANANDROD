package com.androiddevs.wanandroid.ui

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.util.Constants
import com.androiddevs.wanandroid.util.KV
import com.androiddevs.wanandroid.vm.LoginViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.android.synthetic.main.activity_login.login_main
import kotlinx.android.synthetic.main.activity_login.tv_login_success
import kotlinx.android.synthetic.main.fragment_wan_project.progressBar
import kotlinx.android.synthetic.main.login_top.img_back
import kotlinx.android.synthetic.main.wan_login.edit1
import kotlinx.android.synthetic.main.wan_login.edit2
import kotlinx.android.synthetic.main.wan_login.tx_login
import kotlinx.coroutines.launch


@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    private val viewModel: LoginViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        img_back.setOnClickListener {
            finish()
        }

        tx_login.setOnClickListener {
            val userName = edit1.text.toString()
            val password = edit2.text.toString()
            if (userName.isBlank() || password.isBlank()) {
                Toast.makeText(this, "用户名和密码不能为空", Toast.LENGTH_SHORT).show()
            } else {
                viewModel.login(userName, password)
            }
        }

        if (Constants.isLogin()) {
            val loginName = KV.getString(Constants.USER_NAME)
            hideProgressBar()
            tv_login_success?.visibility = View.VISIBLE
            tv_login_success.text = "已登录$loginName"
            login_main.visibility = View.INVISIBLE
        } else {
            setUpViewModel()
        }
    }

    private fun setUpViewModel() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.loginData.collect {
                    when (it) {
                        is ApiResult.Loading -> {
                            showProgressBar()
                        }

                        is ApiResult.Success -> {
                            if (it.message == ApiResult.INIT) {
                                hideProgressBar()
                                tv_login_success?.visibility = View.INVISIBLE
                            } else {
                                Log.i("zxw", "login = ${it.result?.data0}")
                                hideProgressBar()
                                val username = it.result?.data0?.nickname
                                KV.put(Constants.USER_NAME, username)
                                tv_login_success?.visibility = View.VISIBLE
                                tv_login_success.text = "已登录$username"
                                login_main.visibility = View.INVISIBLE
                                Toast.makeText(this@LoginActivity, "登录成功", Toast.LENGTH_SHORT)
                                    .show()
                            }
                        }

                        is ApiResult.Error -> {
                            hideProgressBar()
                            Toast.makeText(this@LoginActivity, it.message, Toast.LENGTH_SHORT)
                                .show()
                        }
                    }
                }
            }
        }
    }


    private fun hideProgressBar() {
        progressBar?.visibility = View.INVISIBLE
    }

    private fun showProgressBar() {
        progressBar?.visibility = View.VISIBLE
        tv_login_success?.visibility = View.INVISIBLE
    }


    private fun hideLogin() {
        login_main.visibility = View.INVISIBLE
    }
}