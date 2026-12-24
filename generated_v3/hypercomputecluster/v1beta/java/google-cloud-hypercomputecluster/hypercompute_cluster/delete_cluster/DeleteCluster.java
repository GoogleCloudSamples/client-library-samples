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

package com.google.cloud.hypercomputecluster.v1beta;

// [START hypercomputecluster_v1beta_hypercomputecluster_cluster_delete]
import com.google.cloud.hypercomputecluster.v1beta.ClusterName;
import com.google.cloud.hypercomputecluster.v1beta.HypercomputeClusterClient;
import com.google.cloud.hypercomputecluster.v1beta.HypercomputeClusterSettings;

public class DeleteCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    deleteCluster(projectId, locationId, clusterId);
  }

  /** Deletes a Hypercompute Cluster in the specified project and location. */
  public static void deleteCluster(String projectId, String locationId, String clusterId)
      throws Exception {
    // Use HTTP/JSON REST transport so regional locations are routed to the regional endpoint.
    HypercomputeClusterSettings settings =
        HypercomputeClusterSettings.newHttpJsonBuilder().build();
    try (HypercomputeClusterClient client = HypercomputeClusterClient.create(settings)) {
      String name = ClusterName.of(projectId, locationId, clusterId).toString();

      // Initiate the cluster deletion and block until the long-running operation finishes.
      client.deleteClusterAsync(name).get();
      System.out.printf("Cluster deleted: %s%n", name);
    }
  }
}
// [END hypercomputecluster_v1beta_hypercomputecluster_cluster_delete]