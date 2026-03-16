package com.benchmark.mcp.tools

import org.http4k.ai.mcp.model.Tool
import org.http4k.ai.mcp.server.capability.ToolCapability
import org.http4k.routing.bind
import toToolResponse

fun ProcessJsonData(): ToolCapability =
    Tool("process_json_data", "Validate and transform JSON by uppercasing string fields") bind { request ->
        val data = request.args["data"] as Map<String, Any>

        mapOf(
            "original_keys" to data.keys,
            "transformed_data" to transformStrings(data),
            "server_type" to "kotlin"
        ).toToolResponse()
    }

@Suppress("UNCHECKED_CAST")
private fun transformStrings(obj: Map<String, Any>): Map<String, Any> =
    obj.mapValues { (_, value) ->
        when (value) {
            is String -> value.uppercase()
            is Map<*, *> -> transformStrings(value as Map<String, Any>)
            else -> value
        }
    }
