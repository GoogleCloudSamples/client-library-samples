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

// [START container_v1_clustermanager_nodepool_create]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.CreateNodePoolRequest;
import com.google.container.v1.NodeConfig;
import com.google.container.v1.NodePool;
import com.google.container.v1.Operation;
import java.io.IOException;

public class CreateNodePool {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    createNodePool(projectId, locationId, clusterId);
  }

  public static void createNodePool(String projectId, String locationId, String clusterId)
      throws IOException {
    // Initialize client with Application Default Credentials
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      NodePool nodePool =
          NodePool.newBuilder()
              .setName("example-node-pool")
              .setInitialNodeCount(1)
              .setConfig(NodeConfig.newBuilder().setMachineType("e2-medium").build())
              .build();

      CreateNodePoolRequest request =
          CreateNodePoolRequest.newBuilder()
              .setParent(parent)
              .setNodePool(nodePool)
              .build();

      Operation response = client.createNodePool(request);
      System.out.printf("Node pool creation initiated. Operation name: %s%n", response.getName());
    }
  }
}
// [END container_v1_clustermanager_nodepool_create]