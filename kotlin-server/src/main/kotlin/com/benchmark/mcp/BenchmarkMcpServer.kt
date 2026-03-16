package com.benchmark.mcp

import com.benchmark.mcp.tools.CalculateFibonacci
import com.benchmark.mcp.tools.FetchExternalData
import com.benchmark.mcp.tools.ProcessJsonData
import com.benchmark.mcp.tools.SimulateDatabaseQuery
import org.http4k.ai.mcp.model.McpEntity
import org.http4k.ai.mcp.protocol.ServerMetaData
import org.http4k.ai.mcp.protocol.Version
import org.http4k.ai.mcp.server.security.NoMcpSecurity
import org.http4k.routing.mcpHttpNonStreaming
import org.http4k.server.Netty
import org.http4k.server.asServer


fun BenchmarkServer() = mcpHttpNonStreaming(
    ServerMetaData(McpEntity.of("benchmark-mcp-kotlin-server"), Version.of("1.0.0")),
    NoMcpSecurity,
    CalculateFibonacci(),
    FetchExternalData(),
    ProcessJsonData(),
    SimulateDatabaseQuery()
)

fun main() {
    BenchmarkServer().asServer(Netty(9080)).start()
}
