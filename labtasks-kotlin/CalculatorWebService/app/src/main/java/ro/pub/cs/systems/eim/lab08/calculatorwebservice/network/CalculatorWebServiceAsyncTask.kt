package ro.pub.cs.systems.eim.lab08.calculatorwebservice.network

import android.os.AsyncTask
import android.util.Log
import android.widget.TextView
import okhttp3.FormBody
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import ro.pub.cs.systems.eim.lab08.calculatorwebservice.general.Constants
import java.io.IOException

class CalculatorWebServiceAsyncTask(
    private val resultTextView: TextView
) : AsyncTask<String, Void, String>() {

    override fun doInBackground(vararg params: String?): String? {
        val operator1 = params[0]?.trim()
        val operator2 = params[1]?.trim()
        val operation = params[2]?.trim()
        val method = params[3]?.toIntOrNull() ?: 0

        // TODO exercise 4
// signal missing values through error messages

// create an instance of a okhttp object

// get method used for sending request from methodsSpinner

// 1. GET
// a) build the URL into a Get object (append the operators / operations to the Internet address)
// b) create an instance of a HttpUrl.Builder object
// c) execute the request, thus generating the result
        if (operator1.isNullOrEmpty() || operator2.isNullOrEmpty()) {
            return Constants.ERROR_MESSAGE_EMPTY
        }

        val client = OkHttpClient()

        try {
            return when (method) {

                // 1) GET
                Constants.GET_OPERATION -> {
                    val url = Constants.GET_WEB_SERVICE_ADDRESS
                        .toHttpUrl()
                        .newBuilder()
                        .addQueryParameter(Constants.OPERATION_ATTRIBUTE, operation)
                        .addQueryParameter(Constants.OPERATOR1_ATTRIBUTE, operator1)
                        .addQueryParameter(Constants.OPERATOR2_ATTRIBUTE, operator2)
                        .build()

                    val request = Request.Builder()
                        .url(url)
                        .get()
                        .build()

                    client.newCall(request).execute().use { response ->
                        response.body?.string()
                    }
                }

                // 2. POST
                // a) build the URL into a PostBody object
                // b) create an instance of a RequestBuilder object
                // c) execute the request, thus generating the result
                Constants.POST_OPERATION -> {
                    val formBody = FormBody.Builder()
                        .add(Constants.OPERATION_ATTRIBUTE, operation ?: "")
                        .add(Constants.OPERATOR1_ATTRIBUTE, operator1)
                        .add(Constants.OPERATOR2_ATTRIBUTE, operator2)
                        .build()

                    val request = Request.Builder()
                        .url(Constants.POST_WEB_SERVICE_ADDRESS)
                        .post(formBody)
                        .build()

                    client.newCall(request).execute().use { response ->
                        response.body?.string()
                    }
                }

                else -> "Unknown method!"
            }
        } catch (ioException: IOException) {
            Log.e(Constants.TAG, "Network error: ${ioException.message}", ioException)
            return "Network error: ${ioException.message}"
        } catch (exception: Exception) {
            Log.e(Constants.TAG, "Error: ${exception.message}", exception)
            return "Error: ${exception.message}"
        }
    }

    override fun onPostExecute(result: String?) {
        // display the result in resultTextView
        resultTextView.text = result ?: ""
    }
}










