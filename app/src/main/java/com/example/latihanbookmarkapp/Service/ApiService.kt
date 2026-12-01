package com.example.latihanbookmarkapp.Service

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

object ApiService {
    private const val BASE_URL = "http://10.0.2.2:5159"

    suspend fun get(
        endpoint: String
    ) = request("GET", endpoint)

    suspend fun post(endpoint: String, body: JSONObject?) = request("POST", endpoint, body)

    suspend fun put(endpoint: String, body: JSONObject?) = request("PUT", endpoint, body)

    suspend fun delete(endpoint: String) = request("DELETE", endpoint)

    private suspend fun request(
        method: String,
        endpoint: String,
        body: JSONObject? = null
    ): ApiResult = withContext(Dispatchers.IO) {
        var connection: HttpURLConnection? = null

        try{
            val url = URL("$BASE_URL/$endpoint")
            connection = url.openConnection() as HttpURLConnection

            connection.apply {
                requestMethod = method
                connectTimeout = 15000
                readTimeout = 15000

                setRequestProperty("Accept", "application/json")

                if(body != null){
                    setRequestProperty("Content-Type", "application/json")

                    doOutput = true

                    outputStream.use {
                        it.write(body.toString().toByteArray(Charsets.UTF_8))
                    }
                }
            }

            val code = connection.responseCode

            android.util.Log.d("API_DEBUG", "URL: $url")
            android.util.Log.d("API_DEBUG", "METHOD: $method")
            android.util.Log.d("API_DEBUG", "STATUS: $code")

            val stream = if(code in 200..299){
                connection.inputStream
            }else{
                connection.errorStream
            }

            val response = stream?.bufferedReader()?.use {
                it.readText()
            }?: ""

            ApiResult(
                succes = code in 200..299,
                statusCode = code,
                body = response,
                message = response
            )
        }catch (e: Exception){
            ApiResult(
                succes = false,
                statusCode = 0,
                body = null,
                message = e.message ?: "Error"
            )
        }finally {
            connection?.disconnect()
        }
    }

    data class ApiResult(
        val succes: Boolean,
        val statusCode: Int,
        val body: String?,
        val message: String
    )
}