package ro.pub.cs.systems.eim.lab08.calculatorwebservice.network

import android.os.AsyncTask
import android.util.Log
import android.widget.TextView
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject

class QuotesAsyncTask(private val quoteTextView: TextView) : AsyncTask<Int, Void, String>() {

    override fun doInBackground(vararg params: Int?): String {
        return try {
            val client = OkHttpClient()
            val url = "https://dummyjson.com/quotes?limit=1"

            val request = Request.Builder().url(url).build()

            client.newCall(request).execute().use { response ->
                val body = response.body?.string()
                if (!response.isSuccessful || body == null) {
                    return "Error: ${response.code}"
                }

                // Parse JSON
                val json = JSONObject(body)
                val quotes = json.getJSONArray("quotes")
                val quote = quotes.getJSONObject(0).getString("quote")
                val author = quotes.getJSONObject(0).getString("author")

                "\"$quote\"\n\n— $author"
            }

        } catch (e: Exception) {
            Log.e("EIM-LAB8", "Quote error: ${e.message}", e)
            "Error: ${e.message}"
        }
    }

    override fun onPostExecute(result: String) {
        quoteTextView.text = result
    }
}
