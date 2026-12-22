package com.kiran.banking.data.repository

import com.kiran.banking.core.result.Result
import com.kiran.banking.data.api.UserApi
import com.kiran.banking.data.api.dto.AddressDto
import com.kiran.banking.data.api.dto.CompanyDto
import com.kiran.banking.data.api.dto.UserDto
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import retrofit2.Response

class UserRepositoryImplTest {

    private lateinit var api: UserApi
    private lateinit var userRepository: UserRepositoryImpl

    @Before
    fun setUp() {
        api = mockk()
        userRepository = UserRepositoryImpl(api)
    }

    @Test
    fun `getCustomer returns Success when api call is successful`() = runTest {
        val sampleUserDto = UserDto(
            id = 1,
            name = "Leanne Graham",
            username = "Bret",
            email = "Sincere@april.biz",
            address = AddressDto("Kulas Light", "Apt. 556", "Gwenborough", "92998-3874"),
            phone = "1-770-736-8031",
            website = "hildegard.org",
            company = CompanyDto("Romaguera-Crona", "Multi-layered", "bs")
        )
        coEvery { api.getUsers() } returns Response.success(listOf(sampleUserDto))

        val result = userRepository.getCustomer()

        assertTrue(result is Result.Success)
        val successResult = result as Result.Success
        assertEquals("Leanne Graham", successResult.data.name)
        assertEquals("Bret", successResult.data.username)
        assertEquals("Sincere@april.biz", successResult.data.email)
    }

    @Test
    fun `getCustomer returns Error when api call returns error code`() = runTest {
        val errorResponseBody = "Server Error".toResponseBody(null)
        coEvery { api.getUsers() } returns Response.error(500, errorResponseBody)

        val result = userRepository.getCustomer()

        assertTrue(result is Result.Error)
        val errorResult = result as Result.Error
        assertEquals(500, errorResult.code)
    }

    @Test
    fun `getCustomer returns Error when exception occurs`() = runTest {
        coEvery { api.getUsers() } throws Exception("Connection refused")

        val result = userRepository.getCustomer()

        assertTrue(result is Result.Error)
        val errorResult = result as Result.Error
        assertEquals(0, errorResult.code)
        assertEquals("Connection refused", errorResult.message)
    }
}
