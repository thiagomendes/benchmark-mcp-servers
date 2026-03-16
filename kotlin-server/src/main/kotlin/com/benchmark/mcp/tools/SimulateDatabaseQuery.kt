package com.benchmark.mcp.tools

import org.http4k.ai.mcp.model.Tool
import org.http4k.ai.mcp.model.int
import org.http4k.ai.mcp.model.string
import org.http4k.ai.mcp.server.capability.ToolCapability
import org.http4k.routing.bind
import se.ansman.kotshi.JsonSerializable
import toToolResponse
import java.time.Instant

fun SimulateDatabaseQuery(): ToolCapability {
    val query = Tool.Arg.string().required("query", "SQL query string")
    val delayMs = Tool.Arg.int().required("delay_ms", "Delay in milliseconds (0-5000)")

    return Tool(
        "simulate_database_query",
        "Simulate a database query with configurable delay",
        query,
        delayMs
    ) bind { request ->
        val queryValue = query(request)
        val delay = delayMs(request)

        require(delay in 0..5000) { "delay_ms must be between 0 and 5000" }

        Thread.sleep(delay.toLong())

        DbQueryResponse(queryValue, delay, Instant.now().toString(), "kotlin").toToolResponse()
    }
}

@JsonSerializable
data class DbQueryResponse(
    val query: String,
    val delay_ms: Int,
    val timestamp: String,
    val server_type: String
)