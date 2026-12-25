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

package com.google.cloud.hypercomputecluster.v1beta;

// [START hypercomputecluster_v1beta_hypercomputecluster_cluster_update]
import com.google.cloud.hypercomputecluster.v1beta.Cluster;
import com.google.cloud.hypercomputecluster.v1beta.HypercomputeClusterClient;
import com.google.cloud.hypercomputecluster.v1beta.HypercomputeClusterSettings;
import com.google.protobuf.FieldMask;

public class UpdateCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    updateCluster(projectId, locationId, clusterId);
  }

  /**
   * Updates the description of an existing Hypercompute Cluster and waits for the operation to
   * complete.
   */
  public static void updateCluster(String projectId, String locationId, String clusterId)
      throws Exception {
    HypercomputeClusterSettings settings = HypercomputeClusterSettings.newHttpJsonBuilder().build();
    try (HypercomputeClusterClient client = HypercomputeClusterClient.create(settings)) {
      Cluster cluster =
          Cluster.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId))
              .setDescription("Updated description for the cluster")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Initiate the update operation and wait for completion
      Cluster response = client.updateClusterAsync(cluster, updateMask).get();
      System.out.println("Updated cluster: " + response.getName());
      System.out.println("Create Time: " + response.getCreateTime().getSeconds());
      System.out.println("Description: " + response.getDescription());
      System.out.println("Reconciling: " + response.getReconciling());
    }
  }
}
// [END hypercomputecluster_v1beta_hypercomputecluster_cluster_update]