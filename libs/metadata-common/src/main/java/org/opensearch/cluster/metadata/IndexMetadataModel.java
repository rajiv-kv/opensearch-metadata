/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.cluster.metadata;

import org.opensearch.Version;
import org.opensearch.common.annotation.PublicApi;

import java.util.Map;
import java.util.Set;

/**
 * Pure data holder class for index metadata without dependencies on OpenSearch core packages.
 * This class follows composition pattern and contains only data fields with getters.
 *
 * @opensearch.api
 */
@PublicApi(since = "1.0.0")
public final class IndexMetadataModel {

    private final String indexName;
    private final String indexUUID;
    private final long version;
    private final long mappingVersion;
    private final long settingsVersion;
    private final long aliasesVersion;
    private final int routingNumShards;
    private final int state;
    private final Map<String, String> settings;
    private final Map<String, Object> mappings;
    private final Set<String> aliases;
    private final Map<String, String> customData;
    private final Set<String> inSyncAllocationIds;
    private final Map<Integer, Set<String>> rolloverInfos;
    private final boolean system;
    private final int numberOfShards;
    private final int numberOfReplicas;
    private final int numberOfSearchOnlyReplicas;
    private final int routingPartitionSize;
    private final int indexTotalShardsPerNodeLimit;
    private final boolean isAppendOnlyIndex;
    private final long[] primaryTerms;
    private final NodeFiltersModel requireFilters;
    private final NodeFiltersModel includeFilters;
    private final NodeFiltersModel excludeFilters;
    private final NodeFiltersModel initialRecoveryFilters;
    private final Version indexCreatedVersion;
    private final Version indexUpgradedVersion;
    private final int routingFactor;
    private final int totalNumberOfShards;
    private final boolean isRemoteSnapshot;

    /**
     * Constructor for IndexMetadataModel
     */
    public IndexMetadataModel(
        String indexName,
        String indexUUID,
        long version,
        long mappingVersion,
        long settingsVersion,
        long aliasesVersion,
        int routingNumShards,
        int state,
        Map<String, String> settings,
        Map<String, Object> mappings,
        Set<String> aliases,
        Map<String, String> customData,
        Set<String> inSyncAllocationIds,
        Map<Integer, Set<String>> rolloverInfos,
        boolean system,
        int numberOfShards,
        int numberOfReplicas,
        int numberOfSearchOnlyReplicas,
        int routingPartitionSize,
        int indexTotalShardsPerNodeLimit,
        boolean isAppendOnlyIndex,
        long[] primaryTerms,
        NodeFiltersModel requireFilters,
        NodeFiltersModel includeFilters,
        NodeFiltersModel excludeFilters,
        NodeFiltersModel initialRecoveryFilters,
        Version indexCreatedVersion,
        Version indexUpgradedVersion,
        int routingFactor,
        int totalNumberOfShards,
        boolean isRemoteSnapshot
    ) {
        this.indexName = indexName;
        this.indexUUID = indexUUID;
        this.version = version;
        this.mappingVersion = mappingVersion;
        this.settingsVersion = settingsVersion;
        this.aliasesVersion = aliasesVersion;
        this.routingNumShards = routingNumShards;
        this.state = state;
        this.settings = settings;
        this.mappings = mappings;
        this.aliases = aliases;
        this.customData = customData;
        this.inSyncAllocationIds = inSyncAllocationIds;
        this.rolloverInfos = rolloverInfos;
        this.system = system;
        this.numberOfShards = numberOfShards;
        this.numberOfReplicas = numberOfReplicas;
        this.numberOfSearchOnlyReplicas = numberOfSearchOnlyReplicas;
        this.routingPartitionSize = routingPartitionSize;
        this.indexTotalShardsPerNodeLimit = indexTotalShardsPerNodeLimit;
        this.isAppendOnlyIndex = isAppendOnlyIndex;
        this.primaryTerms = primaryTerms;
        this.requireFilters = requireFilters;
        this.includeFilters = includeFilters;
        this.excludeFilters = excludeFilters;
        this.initialRecoveryFilters = initialRecoveryFilters;
        this.indexCreatedVersion = indexCreatedVersion;
        this.indexUpgradedVersion = indexUpgradedVersion;
        this.routingFactor = routingFactor;
        this.totalNumberOfShards = totalNumberOfShards;
        this.isRemoteSnapshot = isRemoteSnapshot;
    }

    public String getIndexName() {
        return indexName;
    }

    public String getIndexUUID() {
        return indexUUID;
    }

    public long getVersion() {
        return version;
    }

    public long getMappingVersion() {
        return mappingVersion;
    }

    public long getSettingsVersion() {
        return settingsVersion;
    }

    public long getAliasesVersion() {
        return aliasesVersion;
    }

    public int getRoutingNumShards() {
        return routingNumShards;
    }

    public int getState() {
        return state;
    }

    public Map<String, String> getSettings() {
        return settings;
    }

    public Map<String, Object> getMappings() {
        return mappings;
    }

    public Set<String> getAliases() {
        return aliases;
    }

    public Map<String, String> getCustomData() {
        return customData;
    }

    public Set<String> getInSyncAllocationIds() {
        return inSyncAllocationIds;
    }

    public Map<Integer, Set<String>> getRolloverInfos() {
        return rolloverInfos;
    }

    public boolean isSystem() {
        return system;
    }

    public int getNumberOfShards() {
        return numberOfShards;
    }

    public int getNumberOfReplicas() {
        return numberOfReplicas;
    }

    public int getNumberOfSearchOnlyReplicas() {
        return numberOfSearchOnlyReplicas;
    }

    public int getRoutingPartitionSize() {
        return routingPartitionSize;
    }

    public int getIndexTotalShardsPerNodeLimit() {
        return indexTotalShardsPerNodeLimit;
    }

    public boolean isAppendOnlyIndex() {
        return isAppendOnlyIndex;
    }

    public long[] getPrimaryTerms() {
        return primaryTerms;
    }

    public NodeFiltersModel getRequireFilters() {
        return requireFilters;
    }

    public NodeFiltersModel getIncludeFilters() {
        return includeFilters;
    }

    public NodeFiltersModel getExcludeFilters() {
        return excludeFilters;
    }

    public NodeFiltersModel getInitialRecoveryFilters() {
        return initialRecoveryFilters;
    }

    public Version getIndexCreatedVersion() {
        return indexCreatedVersion;
    }

    public Version getIndexUpgradedVersion() {
        return indexUpgradedVersion;
    }

    public int getRoutingFactor() {
        return routingFactor;
    }

    public int getTotalNumberOfShards() {
        return totalNumberOfShards;
    }

    public boolean isRemoteSnapshot() {
        return isRemoteSnapshot;
    }
}
