package ru.nto.team

import jakarta.servlet.http.HttpServletRequest
import org.springframework.web.util.UriUtils
import java.nio.charset.StandardCharsets

fun rawCode(request: HttpServletRequest): String {
    val path = request.requestURI.removePrefix(request.contextPath)
    val segment = path.split("/").getOrElse(2) { "" }
    return UriUtils.decode(segment, StandardCharsets.UTF_8)
}