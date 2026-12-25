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

// [START bigtable_v2_bigtableinstanceadmin_cluster_create]
import com.google.bigtable.admin.v2.Cluster;
import com.google.bigtable.admin.v2.StorageType;
import com.google.cloud.bigtable.admin.v2.BaseBigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateCluster {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String clusterId = "example-cluster-id";
    String zoneId = "example-zone-id";
    createCluster(projectId, instanceId, clusterId, zoneId);
  }

  public static void createCluster(
      String projectId, String instanceId, String clusterId, String zoneId)
      throws IOException, ExecutionException, InterruptedException {
    try (BigtableInstanceAdminClient adminClient = BigtableInstanceAdminClient.create(projectId)) {
      BaseBigtableInstanceAdminClient client = adminClient.getBaseClient();
      String parent = String.format("projects/%s/instances/%s", projectId, instanceId);
      Cluster cluster =
          Cluster.newBuilder()
              .setLocation(String.format("projects/%s/locations/%s", projectId, zoneId))
              .setServeNodes(1)
              .setDefaultStorageType(StorageType.SSD)
              .build();

      // Wait for the cluster creation operation to complete.
      Cluster response = client.createClusterAsync(parent, clusterId, cluster).get();
      System.out.println("Cluster created: " + response.getName());
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_cluster_create]