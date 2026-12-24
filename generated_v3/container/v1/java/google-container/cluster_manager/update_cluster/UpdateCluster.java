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

// [START container_v1_clustermanager_cluster_update]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.Cluster;
import com.google.container.v1.ClusterUpdate;
import com.google.container.v1.Operation;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    updateCluster(projectId, locationId, clusterId);
  }

  public static void updateCluster(String projectId, String locationId, String clusterId)
      throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      // Fetch the current cluster state to preserve its etag
      Cluster cluster = client.getCluster(name);

      ClusterUpdate update =
          ClusterUpdate.newBuilder()
              .setDesiredMonitoringService("monitoring.googleapis.com/kubernetes")
              .setEtag(cluster.getEtag())
              .build();

      Operation operation = client.updateCluster(name, update);

      String operationName =
          operation.getName().startsWith("projects/")
              ? operation.getName()
              : String.format(
                  "projects/%s/locations/%s/operations/%s",
                  projectId, locationId, operation.getName());

      // Poll the long-running operation until completion
      while (operation.getStatus() != Operation.Status.DONE) {
        TimeUnit.SECONDS.sleep(5);
        operation = client.getOperation(operationName);
      }

      System.out.printf(
          "Cluster updated: %s (Operation status: %s)%n", name, operation.getStatus());
    }
  }
}
// [END container_v1_clustermanager_cluster_update]