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

// [START container_v1beta1_clustermanager_nodepool_update]
import com.google.cloud.container.v1beta1.ClusterManagerClient;
import com.google.container.v1beta1.GetOperationRequest;
import com.google.container.v1beta1.Operation;
import com.google.container.v1beta1.UpdateNodePoolRequest;
import java.util.concurrent.TimeUnit;

public class UpdateNodePool {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    String nodePoolId = "example-node-pool-id";
    updateNodePool(projectId, locationId, clusterId, nodePoolId);
  }

  public static void updateNodePool(
      String projectId, String locationId, String clusterId, String nodePoolId) throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String nodeVersion = "-";
      String imageType = "COS_CONTAINERD";
      String name =
          String.format(
              "projects/%s/locations/%s/clusters/%s/nodePools/%s",
              projectId, locationId, clusterId, nodePoolId);

      UpdateNodePoolRequest request =
          UpdateNodePoolRequest.newBuilder()
              .setName(name)
              .setNodeVersion(nodeVersion)
              .setImageType(imageType)
              .build();

      Operation operation = client.updateNodePool(request);

      String operationPath =
          operation.getName().startsWith("projects/")
              ? operation.getName()
              : String.format(
                  "projects/%s/locations/%s/operations/%s",
                  projectId, locationId, operation.getName());

      GetOperationRequest getOperationRequest =
          GetOperationRequest.newBuilder().setName(operationPath).build();

      // Poll until the node pool update operation reaches completion
      while (operation.getStatus() != Operation.Status.DONE) {
        System.out.println("Waiting for operation to complete...");
        TimeUnit.SECONDS.sleep(5);
        operation = client.getOperation(getOperationRequest);
      }

      System.out.println("Node pool update completed: " + operation.getName());
      System.out.println("Status: " + operation.getStatus());
    }
  }
}
// [END container_v1beta1_clustermanager_nodepool_update]