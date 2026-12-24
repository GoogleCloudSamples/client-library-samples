// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.bigtable.v2;

// [START bigtable_v2_bigtableinstanceadmin_cluster_update]
import com.google.bigtable.admin.v2.Cluster;
import com.google.bigtable.admin.v2.ClusterName;
import com.google.cloud.bigtable.admin.v2.BaseBigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;

public class UpdateCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String clusterId = "example-cluster-id";
    updateCluster(projectId, instanceId, clusterId);
  }

  public static void updateCluster(String projectId, String instanceId, String clusterId)
      throws Exception {
    try (BigtableInstanceAdminClient adminClient = BigtableInstanceAdminClient.create(projectId)) {
      BaseBigtableInstanceAdminClient client = adminClient.getBaseClient();
      // UpdateCluster replaces the full cluster resource.
      // Fetch the existing cluster first to preserve unmodified fields.
      Cluster existingCluster =
          client.getCluster(ClusterName.of(projectId, instanceId, clusterId));

      Cluster cluster =
          existingCluster.toBuilder().clearState().setServeNodes(4).build();

      // Wait for the long-running operation to complete.
      Cluster updatedCluster = client.updateClusterAsync(cluster).get();

      System.out.println("Updated cluster: " + updatedCluster.getName());
      System.out.println("Serve nodes: " + updatedCluster.getServeNodes());
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_cluster_update]