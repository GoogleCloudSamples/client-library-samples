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

// [START alloydb_v1alpha_alloydbadmin_secondarycluster_create]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.Cluster;
import com.google.cloud.alloydb.v1alpha.LocationName;

public class CreateSecondaryCluster {

  public static void main(String[] args) throws Exception {
    String clusterId = "example-cluster-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String primaryClusterId = "example-primary-cluster-id";
    String networkId = "example-network-id";
    createSecondaryCluster(clusterId, projectId, locationId, primaryClusterId, networkId);
  }

  public static void createSecondaryCluster(
      String clusterId,
      String projectId,
      String locationId,
      String primaryClusterId,
      String networkId)
      throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      String primaryClusterName =
          primaryClusterId.contains("/")
              ? primaryClusterId
              : String.format(
                  "projects/%s/locations/%s/clusters/%s", projectId, locationId, primaryClusterId);
      String networkName =
          networkId.contains("/")
              ? networkId
              : String.format("projects/%s/global/networks/%s", projectId, networkId);

      Cluster cluster =
          Cluster.newBuilder()
              .setNetworkConfig(Cluster.NetworkConfig.newBuilder().setNetwork(networkName).build())
              .setSecondaryConfig(
                  Cluster.SecondaryConfig.newBuilder()
                      .setPrimaryClusterName(primaryClusterName)
                      .build())
              .build();

      // CreateSecondaryCluster is a long-running operation; wait for it to complete.
      Cluster response = client.createSecondaryClusterAsync(parent, cluster, clusterId).get();
      System.out.println("Created secondary cluster: " + response.getName());
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_secondarycluster_create]