package com.example.a22gestionfragment

import android.os.Bundle
import android.widget.FrameLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var mDualPane: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var masterFragment: MasterFragment? = null
        val frameLayout = findViewById<FrameLayout?>(R.id.frameLayout)

        if (frameLayout != null) {
            mDualPane = false
            val fragmentTransaction = supportFragmentManager.beginTransaction()
            masterFragment = supportFragmentManager.findFragmentByTag("MASTER") as MasterFragment?
            if (masterFragment == null) {
                masterFragment = MasterFragment()
                fragmentTransaction.add(R.id.frameLayout, masterFragment, "MASTER")
            }
            val detailFragment = supportFragmentManager.findFragmentById(R.id.frameLayoutDetail) as DetailFragment?
            if (detailFragment != null) {
                fragmentTransaction.remove(detailFragment)
            }
            fragmentTransaction.commit()
        } else {
            mDualPane = true
            val fragmentTransaction = supportFragmentManager.beginTransaction()
            masterFragment = supportFragmentManager.findFragmentById(R.id.frameLayoutMaster) as MasterFragment?
            if (masterFragment == null) {
                masterFragment = MasterFragment()
                fragmentTransaction.add(R.id.frameLayoutMaster, masterFragment)
            }
            var detailFragment = supportFragmentManager.findFragmentById(R.id.frameLayoutDetail) as DetailFragment?
            if (detailFragment == null) {
                detailFragment = DetailFragment()
                fragmentTransaction.add(R.id.frameLayoutDetail, detailFragment)
            }
            fragmentTransaction.commit()
        }

        masterFragment?.setOnMasterSelectedListener(object : MasterFragment.OnMasterSelectedListener {
            override fun onItemSelected(position: Int) {
                if (position in Shakespeare.DIALOGUE.indices) {
                    val titulo = Shakespeare.DIALOGUE[position]
                    if (titulo.isNullOrEmpty()) {
                        showObraDetails("TITLE NOT FOUND")
                    } else {
                        showObraDetails(titulo)
                    }
                }
            }
        })
    }

    private fun showObraDetails(parrafos: String?) {
        if (mDualPane) {
            val detailFragment = supportFragmentManager.findFragmentById(R.id.frameLayoutDetail) as DetailFragment?
            detailFragment?.showSelectedObra(parrafos)
        } else {
            val detailFragment = DetailFragment()
            val bundle = Bundle()
            bundle.putString(DetailFragment.KEY_OBRA_NAME, parrafos)
            detailFragment.arguments = bundle

            val fragmentTransaction = supportFragmentManager.beginTransaction()
            fragmentTransaction.replace(R.id.frameLayout, detailFragment)
            fragmentTransaction.addToBackStack(null)
            fragmentTransaction.commit()
        }
    }
}
