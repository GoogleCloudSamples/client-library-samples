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

// [START alloydb_v1_alloydbadmin_secondarycluster_create]
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.Cluster;
import com.google.cloud.alloydb.v1.LocationName;

public class CreateSecondaryCluster {

  public static void main(String[] args) throws Exception {
    String clusterId = "example-cluster-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String primaryClusterName = "projects/example-project-id/locations/example-primary-location-id/clusters/example-primary-cluster-id";
    createSecondaryCluster(clusterId, projectId, locationId, primaryClusterName);
  }

  public static void createSecondaryCluster(
      String clusterId, String projectId, String locationId, String primaryClusterName)
      throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      Cluster.SecondaryConfig secondaryConfig =
          Cluster.SecondaryConfig.newBuilder().setPrimaryClusterName(primaryClusterName).build();
      Cluster cluster = Cluster.newBuilder().setSecondaryConfig(secondaryConfig).build();

      Cluster response = client.createSecondaryClusterAsync(parent, cluster, clusterId).get();
      System.out.println("Created secondary cluster: " + response.getName());
    }
  }
}
// [END alloydb_v1_alloydbadmin_secondarycluster_create]