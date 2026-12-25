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

// [START bigtable_v2_bigtableinstanceadmin_partial_update_cluster]
import com.google.bigtable.admin.v2.Cluster;
import com.google.bigtable.admin.v2.ClusterName;
import com.google.cloud.bigtable.admin.v2.BaseBigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import com.google.protobuf.FieldMask;

public class PartialUpdateCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String clusterId = "example-cluster-id";
    partialUpdateCluster(projectId, instanceId, clusterId);
  }

  public static void partialUpdateCluster(String projectId, String instanceId, String clusterId)
      throws Exception {
    try (BigtableInstanceAdminClient adminClient = BigtableInstanceAdminClient.create(projectId)) {
      BaseBigtableInstanceAdminClient client = adminClient.getBaseClient();
      Cluster cluster =
          Cluster.newBuilder()
              .setName(ClusterName.of(projectId, instanceId, clusterId).toString())
              .setServeNodes(3)
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("serve_nodes").build();

      // Initiates the partial update and waits for the long-running operation to complete.
      Cluster response = client.partialUpdateClusterAsync(cluster, updateMask).get();
      System.out.println("Updated cluster: " + response.getName());
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_partial_update_cluster]