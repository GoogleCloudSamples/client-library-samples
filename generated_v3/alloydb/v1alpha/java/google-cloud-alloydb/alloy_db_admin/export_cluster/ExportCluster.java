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

// [START alloydb_v1alpha_alloydbadmin_export_cluster]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.ClusterName;
import com.google.cloud.alloydb.v1alpha.ExportClusterRequest;
import com.google.cloud.alloydb.v1alpha.ExportClusterResponse;
import com.google.cloud.alloydb.v1alpha.GcsDestination;
import java.util.concurrent.TimeUnit;

public class ExportCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    String database = "example-database";
    String bucketName = "example-bucket-name";
    exportCluster(projectId, locationId, clusterId, database, bucketName);
  }

  /** Exports data from an AlloyDB cluster to a Cloud Storage bucket in SQL format. */
  public static void exportCluster(
      String projectId, String locationId, String clusterId, String database, String bucketName)
      throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      GcsDestination gcsDestination =
          GcsDestination.newBuilder()
              .setUri(String.format("gs://%s/export.sql", bucketName))
              .build();
      String name = ClusterName.of(projectId, locationId, clusterId).toString();
      ExportClusterRequest.SqlExportOptions sqlExportOptions =
          ExportClusterRequest.SqlExportOptions.newBuilder().build();

      ExportClusterRequest request =
          ExportClusterRequest.newBuilder()
              .setName(name)
              .setGcsDestination(gcsDestination)
              .setDatabase(database)
              .setSqlExportOptions(sqlExportOptions)
              .build();

      ExportClusterResponse response = client.exportClusterAsync(request).get(15, TimeUnit.MINUTES);
      System.out.println("Export Destination URI: " + response.getGcsDestination().getUri());
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_export_cluster]