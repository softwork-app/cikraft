import app.softwork.cikraft.MockValueMappingApi
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class MockValueMappingApiTest {
    @Test
    fun testMock() {
        val mockValueMappingApi = MockValueMappingApi(
            values = listOf(
                MockValueMappingApi.Value(
                    "system_a",
                    "table_a",
                    "foo",
                    "system_b",
                    "table_b",
                    "bar"
                )
            )
        )

        assertEquals(
            "bar",
            mockValueMappingApi.getMappedValue(
                "system_a",
                "table_a",
                "foo",
                "system_b",
                "table_b"
            )
        )
        assertNull(
            mockValueMappingApi.getMappedValue(
                "system_a",
                "table_a",
                "bar",
                "system_b",
                "table_b"
            )
        )
    }
}
