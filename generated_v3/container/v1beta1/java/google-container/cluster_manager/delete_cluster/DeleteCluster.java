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

// [START container_v1beta1_clustermanager_cluster_delete]
import com.google.cloud.container.v1beta1.ClusterManagerClient;
import com.google.container.v1beta1.DeleteClusterRequest;
import com.google.container.v1beta1.GetOperationRequest;
import com.google.container.v1beta1.Operation;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class DeleteCluster {

  public static void main(String[] args) throws IOException, InterruptedException {
    String projectId = "example-project-id";
    String locationId = "us-central1-a";
    String clusterId = "example-cluster-id";
    deleteCluster(projectId, locationId, clusterId);
  }

  /** Deletes a GKE cluster and waits for the operation to complete. */
  public static void deleteCluster(String projectId, String locationId, String clusterId)
      throws IOException, InterruptedException {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      DeleteClusterRequest request = DeleteClusterRequest.newBuilder().setName(name).build();
      Operation operation = client.deleteCluster(request);

      String operationName =
          operation.getName().startsWith("projects/")
              ? operation.getName()
              : String.format(
                  "projects/%s/locations/%s/operations/%s",
                  projectId, locationId, operation.getName());

      // Poll the operation until completion.
      while (operation.getStatus() != Operation.Status.DONE
          && operation.getStatus() != Operation.Status.ABORTING) {
        System.out.println("Waiting for cluster deletion to complete...");
        TimeUnit.SECONDS.sleep(5);
        GetOperationRequest operationRequest =
            GetOperationRequest.newBuilder().setName(operationName).build();
        operation = client.getOperation(operationRequest);
      }

      System.out.printf("Cluster deletion finished with status: %s%n", operation.getStatus());
    }
  }
}
// [END container_v1beta1_clustermanager_cluster_delete]