package com.sap.it.api.mapping

/**
 * ValueMapping Api will be used to execute value mapping with the given parameters
 */
public expect interface ValueMappingApi {
    /**
     * Reads/fetches the mapping with the given parameters
     *
     * @param sourceAgency the agency value for mapping to value mapping source
     * @param sourceIdentifier the identifier value which is uniquely represents the source of value mapping
     * @param sourceValue the value which is needed to identify the exact value mapping
     * @param targetAgency the agency value for mapping to value mapping target
     * @param targetIdentifier the identifier value which is uniquely represents the target of value mapping
     */
    public fun getMappedValue(
        sourceAgency: String,
        sourceIdentifier: String,
        sourceValue: String,
        targetAgency: String,
        targetIdentifier: String,
    ): String?
}
