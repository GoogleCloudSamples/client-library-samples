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

package com.google.cloud.alloydb.v1;

// [START alloydb_v1_alloydbadmin_cluster_create]
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.Cluster;
import com.google.cloud.alloydb.v1.UserPassword;

public class CreateCluster {

  public static void main(String[] args) throws Exception {
    String clusterId = "example-cluster-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String networkId = "example-network-id";
    createCluster(clusterId, projectId, locationId, networkId);
  }

  public static void createCluster(
      String clusterId, String projectId, String locationId, String networkId) throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      Cluster cluster =
          Cluster.newBuilder()
              .setNetworkConfig(
                  Cluster.NetworkConfig.newBuilder()
                      .setNetwork(
                          String.format("projects/%s/global/networks/%s", projectId, networkId))
                      .build())
              .setInitialUser(
                  UserPassword.newBuilder()
                      .setUser("postgres")
                      .setPassword("example-password")
                      .build())
              .build();

      Cluster response = client.createClusterAsync(parent, cluster, clusterId).get();
      System.out.println("Cluster created successfully: " + response.getName());
    }
  }
}
// [END alloydb_v1_alloydbadmin_cluster_create]