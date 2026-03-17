import org.http4k.ai.mcp.ToolResponse.Ok
import org.http4k.ai.mcp.model.Content.Text

fun Any.toToolResponse(): Ok = Ok(Text(AppJson.asFormatString(this)))

