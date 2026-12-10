package ru.nto.team

import org.springframework.stereotype.Service

@Service
class StaffService(private val staffRepository: StaffRepository) {
    fun profile(code: String): ProfileDto = ProfileDto(requireStaff(code).fullName)

    fun requireStaff(code: String): Staff {
        if (!Regex("^[A-Za-z0-9]{4}$").matches(code)) throw ApiException(400, "Invalid code format")
        return staffRepository.findByCode(code) ?: throw ApiException(401, "Unauthorized")
    }
}
