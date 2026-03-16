package com.benchmark.mcp.tools

import org.http4k.ai.mcp.model.Tool
import org.http4k.ai.mcp.model.uri
import org.http4k.ai.mcp.server.capability.ToolCapability
import org.http4k.client.JavaHttpClient
import org.http4k.core.Method
import org.http4k.core.Request
import org.http4k.core.Uri
import org.http4k.routing.bind
import se.ansman.kotshi.JsonSerializable
import toToolResponse

fun FetchExternalData(): ToolCapability {
    val endpoint = Tool.Arg.uri().required("endpoint", "Full endpoint URL")

    val http = JavaHttpClient()

    return Tool("fetch_external_data", "Make an HTTP GET request to an external API", endpoint) bind { request ->
        val url = endpoint(request)
        val startTime = System.currentTimeMillis()

        val response = try {
            mapOf(
                "url" to url,
                "status_code" to http(Request.Companion(Method.GET, url)).status.code,
                "response_time_ms" to System.currentTimeMillis() - startTime,
                "server_type" to "kotlin"
            )
            ExternalDataResponse(url, 0, System.currentTimeMillis() - startTime, null, "kotlin")
        } catch (e: Exception) {
            ExternalDataResponse(url, 0, System.currentTimeMillis() - startTime, e.message ?: "Unknown error", "kotlin")
        }

        response.toToolResponse()
    }
}

@JsonSerializable
data class ExternalDataResponse(
    val url: Uri,
    val status_code: Int,
    val response_time_ms: Long,
    val error: String?,
    val server_type: String
)