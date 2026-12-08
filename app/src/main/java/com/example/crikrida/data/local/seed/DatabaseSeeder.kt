package com.example.crikrida.data.local.seed

import com.example.crikrida.data.local.entity.UserEntity
import com.example.crikrida.data.local.entity.UserRole
import com.example.crikrida.data.repository.UserRepository
import com.example.crikrida.security.PasswordHasher

object DatabaseSeeder {

    suspend fun seedInitialUsers(
        userRepository: UserRepository
    ) {
        seedUser(
            userRepository = userRepository,
            name = "Técnico de prueba",
            email = "tech@air.com",
            phone = "8888-8888",
            password = "Tec2026*",
            role = UserRole.TECNICO
        )

        seedUser(
            userRepository = userRepository,
            name = "Administrador de prueba",
            email = "admin@air.com",
            phone = "7777-7777",
            password = "Admin2026*",
            role = UserRole.ADMIN
        )
    }

    private suspend fun seedUser(
        userRepository: UserRepository,
        name: String,
        email: String,
        phone: String,
        password: String,
        role: UserRole
    ) {

        val existingUser =
            userRepository.findByEmail(email)

        if (existingUser == null) {

            val passwordHash =
                PasswordHasher.hash(password)

            val user = UserEntity(
                name = name,
                email = email,
                phone = phone,
                passwordHash = passwordHash,
                isActive = true,
                role = role
            )

            userRepository.insertUser(user)
        }
    }
}
