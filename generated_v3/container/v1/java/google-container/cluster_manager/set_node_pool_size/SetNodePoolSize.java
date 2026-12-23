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

// [START container_v1_clustermanager_set_node_pool_size]
import com.google.container.v1.Operation;
import com.google.container.v1.SetNodePoolSizeRequest;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class SetNodePoolSize {

  public static void main(String[] args) throws IOException, InterruptedException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    String nodePoolId = "example-node-pool-id";
    int nodeCount = 10;
    setNodePoolSize(projectId, locationId, clusterId, nodePoolId, nodeCount);
  }

  public static void setNodePoolSize(
      String projectId, String locationId, String clusterId, String nodePoolId, String nodeCount)
      throws IOException, InterruptedException {
    setNodePoolSize(projectId, locationId, clusterId, nodePoolId, Integer.parseInt(nodeCount));
  }

  public static void setNodePoolSize(
      String projectId, String locationId, String clusterId, String nodePoolId, int nodeCount)
      throws IOException, InterruptedException {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String nodePoolName =
          String.format(
              "projects/%s/locations/%s/clusters/%s/nodePools/%s",
              projectId, locationId, clusterId, nodePoolId);

      SetNodePoolSizeRequest request =
          SetNodePoolSizeRequest.newBuilder()
              .setName(nodePoolName)
              .setNodeCount(nodeCount)
              .build();

      Operation operation = client.setNodePoolSize(request);
      String operationName =
          operation.getName().startsWith("projects/")
              ? operation.getName()
              : String.format(
                  "projects/%s/locations/%s/operations/%s",
                  projectId, locationId, operation.getName());

      // Poll until the resize operation finishes.
      while (operation.getStatus() != Operation.Status.DONE) {
        System.out.println("Waiting for operation to complete...");
        TimeUnit.SECONDS.sleep(5);
        operation = client.getOperation(operationName);
      }

      System.out.printf(
          "Node pool resized successfully. Operation status: %s%n", operation.getStatus());
    }
  }
}
// [END container_v1_clustermanager_set_node_pool_size]