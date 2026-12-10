package ru.nto.team

import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

// TODO: complete request API behavior, responses and errors.
@RestController
@RequestMapping("/api/{code}/requests")
class RequestController(private val service: RequestService) {

    @GetMapping
    fun list(request: HttpServletRequest, @RequestParam(required = false) status: String?) =
        service.list(rawCode(request), status)

    @GetMapping("/{id}")
    fun details(request: HttpServletRequest, @PathVariable id: Long) =
        service.details(rawCode(request), id)

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(request: HttpServletRequest, @RequestBody body: CreateRequestBody) =
        service.create(rawCode(request), body)

    @PostMapping("/{id}/cancel")
    fun cancel(request: HttpServletRequest, @PathVariable id: Long) =
        service.cancel(rawCode(request), id)
}