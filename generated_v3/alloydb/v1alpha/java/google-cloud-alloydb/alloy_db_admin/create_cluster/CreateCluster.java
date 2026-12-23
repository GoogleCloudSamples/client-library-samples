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

package com.google.cloud.alloydb.v1alpha;

// [START alloydb_v1alpha_alloydbadmin_cluster_create]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.Cluster;
import com.google.cloud.alloydb.v1alpha.UserPassword;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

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
      String network = String.format("projects/%s/global/networks/%s", projectId, networkId);
      Cluster cluster =
          Cluster.newBuilder()
              .setNetwork(network)
              .setInitialUser(
                  UserPassword.newBuilder().setPassword("example-secure-password").build())
              .build();

      // Initiate the long-running operation and wait for cluster creation to finish.
      Cluster response =
          client.createClusterAsync(parent, cluster, clusterId).get(15, TimeUnit.MINUTES);
      System.out.println("Created cluster: " + response.getName());
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_cluster_create]