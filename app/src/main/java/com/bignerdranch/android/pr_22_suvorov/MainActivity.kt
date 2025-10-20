package com.bignerdranch.android.pr_22_suvorov

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.EditText
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.snackbar.Snackbar
import org.json.JSONObject
import java.net.URL

class MainActivity : AppCompatActivity() {
    lateinit var city1:EditText
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        getResult("Ekaterinburg")
    }
}
fun getResult(city : String) {
    if(city1.text.toString().isNotEmpty() && city1.text.toString() != null) {
        var key = "2bc9f06aa07059d24309797fa17f630f"
        var url = "https://api.openweathermap.org/data/2.5/weather?q="+city1.text+"g&appid="+key+"&units=metric&lang=ru"
        val queue = Volley.newRequestQueue(this)
        val stringRequest = StringRequest(Request.Method.GET,
            url,
            {
                response ->
                val obj = JSONObject(response)
                val temp = obj.getJSONObject("")
                Log.d("MyLog", "Response: ${temp.getString("temp")}")
            },
            {
                Log.d("MyLog", "Volley Error: $it")
            }
        )
        queue.add(stringRequest)
    }
    else
    {

    }

}
