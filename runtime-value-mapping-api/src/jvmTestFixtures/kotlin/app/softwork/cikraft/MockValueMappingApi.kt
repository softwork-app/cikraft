package app.softwork.cikraft

import com.sap.it.api.mapping.ValueMappingApi
import kotlinx.serialization.Serializable

class MockValueMappingApi(val values: Iterable<Value>) : ValueMappingApi {
    override fun getMappedValue(
        sourceAgency: String,
        sourceIdentifier: String,
        sourceValue: String,
        targetAgency: String,
        targetIdentifier: String
    ): String? {
        for (value in values) {
            if (
                value.sourceAgency == sourceAgency
                && value.sourceIdentifier == sourceIdentifier
                && value.sourceValue == sourceValue
                && value.targetAgency == targetAgency
                && value.targetIdentifier == targetIdentifier
                ) {
                return value.targetValue
            }
        }
        return null
    }

    @Serializable
    data class Value(
        val sourceAgency: String,
        val sourceIdentifier: String,
        val sourceValue: String,
        val targetAgency: String,
        val targetIdentifier: String,
        val targetValue: String,
    )
}
