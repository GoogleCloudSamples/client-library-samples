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

// [START alloydb_v1alpha_alloydbadmin_clusters_list]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.Cluster;
import java.io.IOException;

public class ListClusters {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listClusters(projectId, locationId);
  }

  public static void listClusters(String projectId, String locationId) throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      for (Cluster cluster : client.listClusters(parent).iterateAll()) {
        System.out.println("Cluster name: " + cluster.getName());
        System.out.println("Cluster state: " + cluster.getState());
        System.out.println("Cluster UID: " + cluster.getUid());
      }
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_clusters_list]