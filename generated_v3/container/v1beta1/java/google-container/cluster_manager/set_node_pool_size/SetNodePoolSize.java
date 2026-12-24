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

package com.google.cloud.container.v1beta1;

// [START container_v1beta1_clustermanager_set_node_pool_size]
import com.google.cloud.container.v1beta1.ClusterManagerClient;
import com.google.container.v1beta1.Operation;
import com.google.container.v1beta1.SetNodePoolSizeRequest;

public class SetNodePoolSize {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    String nodePoolId = "example-node-pool-id";
    setNodePoolSize(projectId, locationId, clusterId, nodePoolId);
  }

  public static void setNodePoolSize(
      String projectId, String locationId, String clusterId, String nodePoolId) throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      int nodeCount = 3;

      String nodePoolName =
          String.format(
              "projects/%s/locations/%s/clusters/%s/nodePools/%s",
              projectId, locationId, clusterId, nodePoolId);

      SetNodePoolSizeRequest request =
          SetNodePoolSizeRequest.newBuilder()
              .setName(nodePoolName)
              .setNodeCount(nodeCount)
              .build();

      Operation response = client.setNodePoolSize(request);
      System.out.printf(
          "Node pool resize operation initiated: %s (Status: %s)%n",
          response.getName(), response.getStatus());
    }
  }
}
// [END container_v1beta1_clustermanager_set_node_pool_size]