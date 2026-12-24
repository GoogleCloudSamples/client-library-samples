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

// [START dataproc_v1_clustercontroller_cluster_delete]
import com.google.cloud.dataproc.v1.ClusterControllerClient;
import com.google.cloud.dataproc.v1.ClusterControllerSettings;

public class DeleteCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String region = "example-region";
    String clusterName = "example-cluster_name";
    deleteCluster(projectId, region, clusterName);
  }

  public static void deleteCluster(String projectId, String region, String clusterName)
      throws Exception {
    // Dataproc operations require a regional endpoint.
    String endpoint = String.format("%s-dataproc.googleapis.com:443", region);
    ClusterControllerSettings settings =
        ClusterControllerSettings.newBuilder().setEndpoint(endpoint).build();

    try (ClusterControllerClient client = ClusterControllerClient.create(settings)) {
      // Initiate cluster deletion and wait for the long-running operation to complete.
      client.deleteClusterAsync(projectId, region, clusterName).get();
      System.out.printf("Cluster '%s' deleted successfully.%n", clusterName);
    }
  }
}
// [END dataproc_v1_clustercontroller_cluster_delete]