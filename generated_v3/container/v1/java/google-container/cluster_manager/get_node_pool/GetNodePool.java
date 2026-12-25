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

// [START container_v1_clustermanager_nodepool_get]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.GetNodePoolRequest;
import com.google.container.v1.NodePool;
import java.io.IOException;

public class GetNodePool {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String nodePoolId = "example-node_pool_id";
    getNodePool(projectId, locationId, clusterId, nodePoolId);
  }

  public static void getNodePool(
      String projectId, String locationId, String clusterId, String nodePoolId) throws Exception {
    // Initialize client that will be closed automatically with resource management
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/clusters/%s/nodePools/%s",
              projectId, locationId, clusterId, nodePoolId);

      GetNodePoolRequest request = GetNodePoolRequest.newBuilder().setName(name).build();

      NodePool response = client.getNodePool(request);

      System.out.println("Node pool retrieved successfully.");
      System.out.println("Name: " + response.getName());
      System.out.println("Status: " + response.getStatus());
      System.out.println("Node count: " + response.getInitialNodeCount());
      System.out.println("Version: " + response.getVersion());
    }
  }
}
// [END container_v1_clustermanager_nodepool_get]