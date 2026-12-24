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

// [START alloydb_v1_alloydbadmin_export_cluster]
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.ClusterName;
import com.google.cloud.alloydb.v1.ExportClusterRequest;
import com.google.cloud.alloydb.v1.ExportClusterResponse;
import com.google.cloud.alloydb.v1.GcsDestination;

public class ExportCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String gcsUri = "example-gcs_uri";
    String database = "example-database";
    exportCluster(projectId, locationId, clusterId, gcsUri, database);
  }

  public static void exportCluster(
      String projectId, String locationId, String clusterId, String gcsUri, String database)
      throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      GcsDestination gcsDestination = GcsDestination.newBuilder().setUri(gcsUri).build();
      String name = ClusterName.of(projectId, locationId, clusterId).toString();
      ExportClusterRequest.SqlExportOptions sqlExportOptions =
          ExportClusterRequest.SqlExportOptions.newBuilder().build();

      ExportClusterRequest request =
          ExportClusterRequest.newBuilder()
              .setName(name)
              .setGcsDestination(gcsDestination)
              .setSqlExportOptions(sqlExportOptions)
              .setDatabase(database)
              .build();

      // ExportCluster is a long-running operation; wait for it to complete.
      ExportClusterResponse response = client.exportClusterAsync(request).get();
      System.out.println("Cluster exported successfully: " + response);
    }
  }
}
// [END alloydb_v1_alloydbadmin_export_cluster]