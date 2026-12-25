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

package com.google.cloud.container.v1;

// [START container_v1_clustermanager_nodepool_delete]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.DeleteNodePoolRequest;
import com.google.container.v1.Operation;
import java.io.IOException;

public class DeleteNodePool {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String nodePoolId = "example-node_pool_id";
    deleteNodePool(projectId, locationId, clusterId, nodePoolId);
  }

  public static void deleteNodePool(
      String projectId, String locationId, String clusterId, String nodePoolId) throws Exception {
    // Initialize the client that manages cluster operations
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/clusters/%s/nodePools/%s",
              projectId, locationId, clusterId, nodePoolId);

      DeleteNodePoolRequest request = DeleteNodePoolRequest.newBuilder().setName(name).build();

      Operation response = client.deleteNodePool(request);
      System.out.println("Node pool deletion initiated. Operation name: " + response.getName());
      System.out.println("Current operation status: " + response.getStatus());
    }
  }
}
// [END container_v1_clustermanager_nodepool_delete]