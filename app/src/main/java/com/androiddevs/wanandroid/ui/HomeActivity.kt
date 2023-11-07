package com.androiddevs.wanandroid.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupWithNavController
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.mvvmnewsapp.ui.NewsActivity
import com.androiddevs.wanandroid.ui.fragment.home.HomeFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.android.synthetic.main.activity_home.drawerLayout
import kotlinx.android.synthetic.main.activity_home.leftNav
import kotlinx.android.synthetic.main.activity_home.toolbar
import kotlinx.android.synthetic.main.activity_news.bottomNav

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
@AndroidEntryPoint
class HomeActivity : AppCompatActivity() {

    private lateinit var navHostFragment: NavHostFragment
    private lateinit var navController: NavController
    lateinit var appBarConfiguration: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)
        Log.i("zxw", "onViewCreated HomeActivity")
        setUpNav()
    }

    private fun setUpNav() {
        navHostFragment =
            supportFragmentManager.findFragmentById(R.id.homeNavHostFragment) as NavHostFragment
        navController = navHostFragment.navController
        navController.addOnDestinationChangedListener { _, des, _ ->
            when (des.id) {
                R.id.homeFragment -> {
                    showBottomNav()
                    toolbar.title = resources.getString(R.string.wan_home_title)
                }

                R.id.projectFragment -> {
                    showBottomNav()
                    toolbar.title = resources.getString(R.string.wan_project_title)
                }

                R.id.navigationMainFragment -> {
                    showBottomNav()
                    toolbar.title = resources.getString(R.string.wan_article_navi)
                }

                R.id.collectFragment -> {
                    showBottomNav()
                    toolbar.title = resources.getString(R.string.wan_article_collect)
                }

                R.id.articleDetailFragment -> {
                    hideBottomNav()
                    toolbar.title = resources.getString(R.string.wan_article_title)
                }

                R.id.knowledgeArticleListFragment -> {
                    hideBottomNav()
                    toolbar.title = resources.getString(R.string.wan_article_navi_article)
                }

                else -> hideBottomNav()
            }
        }
        appBarConfiguration = AppBarConfiguration(navController.graph, drawerLayout)
        toolbar.setupWithNavController(navController, appBarConfiguration)
        leftNav.setupWithNavController(navController)
        bottomNav.setupWithNavController(navHostFragment.navController)

        toolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.menu_mvvm -> {
                    startActivity(Intent(this@HomeActivity, NewsActivity::class.java))
                }
                R.id.menu_login -> {
                    // 返回刷新逻辑
                    startActivity(Intent(this@HomeActivity, LoginActivity::class.java))
                }
                else -> {

                }
            }
            true
        }
    }

    private fun showBottomNav() {
        bottomNav.visibility = View.VISIBLE
    }

    private fun hideBottomNav() {
        bottomNav.visibility = View.GONE
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }
}