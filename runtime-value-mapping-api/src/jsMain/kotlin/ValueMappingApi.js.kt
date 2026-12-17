package com.sap.it.api.mapping

public actual interface ValueMappingApi {
    public actual fun getMappedValue(
        sourceAgency: String,
        sourceIdentifier: String,
        sourceValue: String,
        targetAgency: String,
        targetIdentifier: String
    ): String?
}
