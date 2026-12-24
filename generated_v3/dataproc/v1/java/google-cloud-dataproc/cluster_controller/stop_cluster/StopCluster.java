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

package com.google.cloud.dataproc.v1;

// [START dataproc_v1_clustercontroller_stop_cluster]
import com.google.cloud.dataproc.v1.Cluster;
import com.google.cloud.dataproc.v1.ClusterControllerClient;
import com.google.cloud.dataproc.v1.ClusterControllerSettings;
import com.google.cloud.dataproc.v1.StopClusterRequest;
import java.util.concurrent.TimeUnit;

public class StopCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String region = "example-region";
    String clusterName = "example-cluster_name";
    stopCluster(projectId, region, clusterName);
  }

  /** Stops a running Dataproc cluster and waits for the operation to complete. */
  public static void stopCluster(String projectId, String region, String clusterName)
      throws Exception {
    String endpoint = String.format("%s-dataproc.googleapis.com:443", region);
    ClusterControllerSettings settings =
        ClusterControllerSettings.newBuilder().setEndpoint(endpoint).build();
    try (ClusterControllerClient client = ClusterControllerClient.create(settings)) {
      StopClusterRequest request =
          StopClusterRequest.newBuilder()
              .setProjectId(projectId)
              .setRegion(region)
              .setClusterName(clusterName)
              .build();

      // StopCluster is a long-running operation. Wait for the operation to complete.
      Cluster response = client.stopClusterAsync(request).get(10, TimeUnit.MINUTES);
      System.out.printf("Cluster stopped successfully: %s%n", response.getClusterName());
      System.out.printf("Cluster UUID: %s%n", response.getClusterUuid());
      System.out.printf("Status: %s%n", response.getStatus().getState());
    }
  }
}
// [END dataproc_v1_clustercontroller_stop_cluster]