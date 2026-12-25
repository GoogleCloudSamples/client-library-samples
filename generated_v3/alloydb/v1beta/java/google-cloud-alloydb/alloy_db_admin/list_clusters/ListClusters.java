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

// [START alloydb_v1beta_alloydbadmin_clusters_list]
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.Cluster;
import java.io.IOException;

public class ListClusters {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listClusters(projectId, locationId);
  }

  public static void listClusters(String projectId, String locationId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      // List all clusters in the specified parent location.
      for (Cluster cluster : client.listClusters(parent).iterateAll()) {
        System.out.println("Cluster name: " + cluster.getName());
        System.out.println("Cluster state: " + cluster.getState());
        System.out.println("Cluster type: " + cluster.getClusterType());
      }
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_clusters_list]