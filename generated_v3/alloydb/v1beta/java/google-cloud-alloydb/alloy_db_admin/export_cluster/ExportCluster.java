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

// [START alloydb_v1beta_alloydbadmin_export_cluster]
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.ClusterName;
import com.google.cloud.alloydb.v1beta.ExportClusterRequest;
import com.google.cloud.alloydb.v1beta.GcsDestination;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ExportCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    String gcsUri = "gs://example-bucket/export.sql";
    String database = "example-database";
    exportCluster(projectId, locationId, clusterId, gcsUri, database);
  }

  public static void exportCluster(
      String projectId, String locationId, String clusterId, String gcsUri, String database)
      throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String name = ClusterName.of(projectId, locationId, clusterId).toString();
      GcsDestination gcsDestination = GcsDestination.newBuilder().setUri(gcsUri).build();
      ExportClusterRequest.SqlExportOptions sqlExportOptions =
          ExportClusterRequest.SqlExportOptions.newBuilder().build();

      ExportClusterRequest request =
          ExportClusterRequest.newBuilder()
              .setName(name)
              .setGcsDestination(gcsDestination)
              .setSqlExportOptions(sqlExportOptions)
              .setDatabase(database)
              .build();

      // Initiate the export operation and wait for completion.
      client.exportClusterAsync(request).get();
      System.out.println("Cluster exported successfully: " + name);
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_export_cluster]