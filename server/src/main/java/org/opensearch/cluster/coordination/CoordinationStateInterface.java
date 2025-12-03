/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.cluster.coordination;

import org.opensearch.cluster.ClusterState;
import org.opensearch.cluster.node.DiscoveryNode;
import org.opensearch.cluster.node.DiscoveryNodes;

import java.io.IOException;
import java.util.Optional;

public interface CoordinationStateInterface {
    public static interface CoordinationData {

        // CoordinationMetadata
        // DiscoveryNodes
        // Any metadata

        public long term();

        public long version();

        CoordinationMetadata.VotingConfiguration getLastAcceptedConfiguration();

        CoordinationMetadata.VotingConfiguration getLastCommittedConfiguration();

        DiscoveryNodes nodes();

        String clusterUUID();

        String stateUUID();

        boolean clusterUUIDCommitted();

        <T> T metadata();

    }

    // state related methods
    // minimum a persitence should implement
    long getCurrentTerm();

    CoordinationData getLastAcceptedState();

    long getLastPublishedVersion();

    default public long getLastAcceptedTerm() {
        return getLastAcceptedState().term();
    }

    default long getLastAcceptedVersion() {
        return getLastAcceptedState().version();
    }

    default CoordinationMetadata.VotingConfiguration getLastCommittedConfiguration() {
        return getLastAcceptedState().getLastCommittedConfiguration();
    }

    default CoordinationMetadata.VotingConfiguration getLastAcceptedConfiguration() {
        return getLastAcceptedState().getLastAcceptedConfiguration();
    }

    boolean joinVotesHaveQuorumFor(CoordinationMetadata.VotingConfiguration newConfig);

    void setInitialState(CoordinationData build);

    void handlePrePublish(ClusterState clusterState);

    PublishRequest handleClientValue(CoordinationData clusterState);

    void handleCommit(ApplyCommitRequest applyCommitRequest);

    PublishResponse handlePublishRequest(PublishRequest publishRequest);

    Optional<ApplyCommitRequest> handlePublishResponse(DiscoveryNode sourceNode, PublishResponse publishResponse);

    Join handleStartJoin(StartJoinRequest startJoinRequest);

    boolean handleJoin(Join join);

    // quorum

    boolean isPublishQuorum(CoordinationState.VoteCollection votes);

    boolean isElectionQuorum(CoordinationState.VoteCollection expectedVotes);

    boolean electionWon();

    boolean containsJoinVoteFor(DiscoveryNode node);

    void close() throws IOException;

    public static interface MetadataStateReference {

        public String getMetadataType();

        public String getVersion();

        public String getPersistenceProvider();

        public Object getPersistedState();

    }

    public static class ClusterMetaReference {
        private MetadataStateReference indexMetadata;
        private MetadataStateReference routingMetadata;
        private MetadataStateReference nodeMetadata;
        private MetadataStateReference blocksMetadata;
        private CoordinationMetadata coordinationMetadata;

        public ClusterMetaReference(ClusterState applierState) {
            this.applierState = applierState;
        }

        private ClusterState applierState = null;

        public ClusterState getClusterState() {
            return applierState;
        }

    }

    public static class MetaState {
        public final boolean isFull;
        public final ClusterState clusterState;

        public MetaState(boolean isFull, ClusterState clusterState) {
            this.isFull = isFull;
            this.clusterState = clusterState;
        }
    }

    private ClusterState getClusterStateFromMetaState() {
        return null;
    }

}
