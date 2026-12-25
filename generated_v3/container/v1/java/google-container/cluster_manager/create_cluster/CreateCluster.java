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

// [START container_v1_clustermanager_cluster_create]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.Cluster;
import com.google.container.v1.Operation;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    createCluster(projectId, locationId);
  }

  public static void createCluster(String projectId, String locationId) throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      Cluster cluster =
          Cluster.newBuilder()
              .setName("example-cluster")
              .setDescription("Sample GKE Cluster")
              .setInitialNodeCount(1)
              .build();

      Operation operation = client.createCluster(parent, cluster);
      String operationName =
          operation.getName().startsWith("projects/")
              ? operation.getName()
              : String.format("%s/operations/%s", parent, operation.getName());

      // Poll until the operation completes
      long timeout = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(20);
      while (operation.getStatus() != Operation.Status.DONE) {
        if (operation.getStatus() == Operation.Status.ABORTING) {
          throw new ExecutionException(
              new RuntimeException("Cluster creation failed: " + operation.getStatusMessage()));
        }
        if (System.currentTimeMillis() > timeout) {
          throw new TimeoutException("Cluster creation timed out.");
        }
        TimeUnit.SECONDS.sleep(10);
        operation = client.getOperation(operationName);
      }

      System.out.printf("Cluster created: %s%n", cluster.getName());
      System.out.printf("Status: %s%n", operation.getStatus());
    }
  }
}
// [END container_v1_clustermanager_cluster_create]