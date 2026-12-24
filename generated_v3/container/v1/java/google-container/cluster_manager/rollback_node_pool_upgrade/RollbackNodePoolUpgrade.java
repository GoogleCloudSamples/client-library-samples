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

// [START container_v1_clustermanager_rollback_node_pool_upgrade]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.Operation;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class RollbackNodePoolUpgrade {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String nodePoolId = "example-node_pool_id";
    rollbackNodePoolUpgrade(projectId, locationId, clusterId, nodePoolId);
  }

  public static void rollbackNodePoolUpgrade(
      String projectId, String locationId, String clusterId, String nodePoolId)
      throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/clusters/%s/nodePools/%s",
              projectId, locationId, clusterId, nodePoolId);

      // Trigger the node pool upgrade rollback
      Operation operation = client.rollbackNodePoolUpgrade(name);
      String operationName =
          operation.getName().startsWith("projects/")
              ? operation.getName()
              : String.format(
                  "projects/%s/locations/%s/operations/%s",
                  projectId, locationId, operation.getName());

      // Wait for the long-running operation to complete
      long timeoutMillis = TimeUnit.MINUTES.toMillis(15);
      long startTime = System.currentTimeMillis();
      while (operation.getStatus() != Operation.Status.DONE) {
        if (System.currentTimeMillis() - startTime > timeoutMillis) {
          throw new TimeoutException("Operation timed out waiting for completion.");
        }
        TimeUnit.SECONDS.sleep(5);
        operation = client.getOperation(operationName);
      }

      System.out.printf(
          "Rollback node pool upgrade completed with status: %s%n", operation.getStatus());
    }
  }
}
// [END container_v1_clustermanager_rollback_node_pool_upgrade]