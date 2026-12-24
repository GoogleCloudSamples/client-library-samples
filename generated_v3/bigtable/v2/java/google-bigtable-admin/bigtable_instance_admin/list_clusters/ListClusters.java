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

package com.google.cloud.bigtable.v2;

// [START bigtable_v2_bigtableinstanceadmin_clusters_list]
import com.google.bigtable.admin.v2.Cluster;
import com.google.bigtable.admin.v2.ListClustersResponse;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import java.io.IOException;

public class ListClusters {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    listClusters(projectId, instanceId);
  }

  /** Lists clusters in a Bigtable instance. */
  public static void listClusters(String projectId, String instanceId) throws IOException {
    try (BigtableInstanceAdminClient client = BigtableInstanceAdminClient.create(projectId)) {
      String parent = String.format("projects/%s/instances/%s", projectId, instanceId);
      ListClustersResponse response = client.getBaseClient().listClusters(parent);
      for (Cluster cluster : response.getClustersList()) {
        System.out.printf(
            "Cluster name: %s, Location: %s%n", cluster.getName(), cluster.getLocation());
      }
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_clusters_list]