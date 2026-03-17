package com.benchmark.mcp.tools

import org.http4k.ai.mcp.model.Tool
import org.http4k.ai.mcp.model.int
import org.http4k.ai.mcp.server.capability.ToolCapability
import org.http4k.routing.bind
import se.ansman.kotshi.JsonSerializable
import toToolResponse

fun CalculateFibonacci(): ToolCapability {
    val n = Tool.Arg.int().required("n", "Integer between 0 and 40")

    fun fibonacci(n: Int): Int = if (n <= 1) n else fibonacci(n - 1) + fibonacci(n - 2)

    return Tool("calculate_fibonacci", "Calculate the Nth Fibonacci number recursively", n) bind { request ->
        val value = n(request)

        require(value in 0..40) { "n must be between 0 and 40" }

        FibonacciResponse(value, fibonacci(value), "kotlin").toToolResponse()
    }
}

@JsonSerializable
data class FibonacciResponse(val input: Int, val result: Int, val server_type: String)