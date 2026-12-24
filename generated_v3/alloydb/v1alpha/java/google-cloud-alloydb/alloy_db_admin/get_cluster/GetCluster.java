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

// [START alloydb_v1alpha_alloydbadmin_cluster_get]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.Cluster;
import com.google.cloud.alloydb.v1alpha.ClusterName;
import java.io.IOException;

public class GetCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    getCluster(projectId, locationId, clusterId);
  }

  public static void getCluster(String projectId, String locationId, String clusterId)
      throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String name = ClusterName.of(projectId, locationId, clusterId).toString();
      Cluster cluster = client.getCluster(name);

      System.out.println("Cluster name: " + cluster.getName());
      System.out.println("Cluster state: " + cluster.getState());
      System.out.println("Cluster type: " + cluster.getClusterType());
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_cluster_get]