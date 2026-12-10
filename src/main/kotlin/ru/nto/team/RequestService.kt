package ru.nto.team

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.Clock
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

@Service
class RequestService(
    private val staffService: StaffService,
    private val requests: PassRequestRepository,
    private val clock: Clock,
) {
    @Transactional(readOnly = true)
    fun list(code: String, status: String?): List<RequestListDto> {
        val staff = staffService.requireStaff(code)
        return requests.findByHostIdOrderByValidFromAscIdAsc(staff.id).map { it.toListDto() }
    }

    @Transactional(readOnly = true)
    fun details(code: String, id: Long): RequestDetailsDto {
        val staff = staffService.requireStaff(code)
        val request = requests.findByIdAndHostId(id, staff.id) ?: throw ApiException(404, "Request not found")
        return request.toDetailsDto()
    }

    @Transactional
    fun create(code: String, body: CreateRequestBody): RequestDetailsDto {
        val staff = staffService.requireStaff(code)
        val now = LocalDateTime.now(clock).truncatedTo(ChronoUnit.SECONDS)
        val request = PassRequest(
            host = staff,
            fullName = body.fullName.orEmpty().trim(),
            phone = body.phone.orEmpty().trim(),
            organization = body.organization?.trim()?.ifEmpty { null },
            purpose = body.purpose.orEmpty().trim(),
            validFrom = LocalDateTime.parse(body.validFrom.orEmpty().trim()),
            validTo = LocalDateTime.parse(body.validTo.orEmpty().trim()),
            status = RequestStatus.PENDING,
            comment = null,
            createdAt = now,
            updatedAt = now,
        )
        return requests.save(request).toDetailsDto()
    }

    @Transactional
    fun cancel(code: String, id: Long): RequestDetailsDto {
        val staff = staffService.requireStaff(code)
        val request = requests.findByIdAndHostId(id, staff.id) ?: throw ApiException(404, "Request not found")
        request.status = RequestStatus.CANCELLED
        request.updatedAt = LocalDateTime.now(clock).truncatedTo(ChronoUnit.SECONDS)
        return request.toDetailsDto()
    }

    fun decide(id: Long, body: DecisionBody): RequestDetailsDto = throw ApiException(501, "Task not implemented")
}
