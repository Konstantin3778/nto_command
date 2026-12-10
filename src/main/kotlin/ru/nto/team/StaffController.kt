package ru.nto.team

import org.springframework.web.bind.annotation.*
import jakarta.servlet.http.HttpServletRequest

// TODO: complete auth API behavior; this compilable route delegates to an unfinished service.
@RestController
class StaffController(private val service: StaffService) {
    @GetMapping("/api/{code}/auth")
    fun profile(request: HttpServletRequest) = service.profile(rawCode(request))
}