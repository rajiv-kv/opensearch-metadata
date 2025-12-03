/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.common.remote;

/**
 * Interface representing uploaded metadata
 */
public interface UploadedMetadata {
    /**
     * Gets the component or part of the system this upload belongs to.
     *
     * @return A string identifying the component
     */
    String getComponent();

    /**
     * Gets the name of the file that was uploaded
     *
     * @return The name of the uploaded file as a string
     */
    String getUploadedFilename();
}
