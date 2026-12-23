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

package com.google.cloud.alloydb.v1beta;

// [START alloydb_v1beta_alloydbadmin_cluster_create]
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.Cluster;
import com.google.cloud.alloydb.v1beta.UserPassword;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateCluster {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String clusterId = "example-cluster_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String networkId = "example-network_id";
    createCluster(clusterId, projectId, locationId, networkId);
  }

  public static void createCluster(
      String clusterId, String projectId, String locationId, String networkId)
      throws IOException, ExecutionException, InterruptedException {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      Cluster cluster =
          Cluster.newBuilder()
              .setNetworkConfig(
                  Cluster.NetworkConfig.newBuilder()
                      .setNetwork(
                          String.format("projects/%s/global/networks/%s", projectId, networkId)))
              .setInitialUser(UserPassword.newBuilder().setPassword("AlloyDB#SecretPass123"))
              .build();

      // CreateCluster is a long-running operation; wait for it to complete.
      Cluster response = client.createClusterAsync(parent, cluster, clusterId).get();
      System.out.println("Cluster created: " + response.getName());
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_cluster_create]