/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.cluster.metadata;

import org.opensearch.common.annotation.PublicApi;

import java.util.Map;

/**
 * Pure data holder for node filter information without dependencies on OpenSearch core packages.
 *
 * @opensearch.api
 */
@PublicApi(since = "1.0.0")
public final class NodeFiltersModel {

    private final int opType; // 0 = AND, 1 = OR
    private final Map<String, String[]> filters;

    public NodeFiltersModel(int opType, Map<String, String[]> filters) {
        this.opType = opType;
        this.filters = filters;
    }

    public int getOpType() {
        return opType;
    }

    public Map<String, String[]> getFilters() {
        return filters;
    }
}
