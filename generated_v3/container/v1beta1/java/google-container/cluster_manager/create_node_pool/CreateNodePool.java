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

// [START container_v1beta1_clustermanager_nodepool_create]
import com.google.cloud.container.v1beta1.ClusterManagerClient;
import com.google.container.v1beta1.CreateNodePoolRequest;
import com.google.container.v1beta1.GetOperationRequest;
import com.google.container.v1beta1.NodePool;
import com.google.container.v1beta1.Operation;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class CreateNodePool {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    createNodePool(projectId, locationId, clusterId);
  }

  public static void createNodePool(String projectId, String locationId, String clusterId)
      throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      NodePool nodePool =
          NodePool.newBuilder()
              .setName("example-node-pool")
              .setInitialNodeCount(3)
              .build();

      String parent =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);
      CreateNodePoolRequest request =
          CreateNodePoolRequest.newBuilder()
              .setParent(parent)
              .setNodePool(nodePool)
              .build();

      Operation operation = client.createNodePool(request);

      while (operation.getStatus() != Operation.Status.DONE) {
        TimeUnit.SECONDS.sleep(5);
        String operationName =
            operation.getName().startsWith("projects/")
                ? operation.getName()
                : String.format(
                    "projects/%s/locations/%s/operations/%s",
                    projectId, locationId, operation.getName());
        GetOperationRequest getOperationRequest =
            GetOperationRequest.newBuilder().setName(operationName).build();
        operation = client.getOperation(getOperationRequest);
      }

      System.out.printf("Node pool created successfully: %s%n", nodePool.getName());
    }
  }
}
// [END container_v1beta1_clustermanager_nodepool_create]