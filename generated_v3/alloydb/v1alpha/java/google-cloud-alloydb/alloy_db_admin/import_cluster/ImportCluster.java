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

// [START alloydb_v1alpha_alloydbadmin_import_cluster]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.ClusterName;
import com.google.cloud.alloydb.v1alpha.ImportClusterRequest;
import com.google.cloud.alloydb.v1alpha.ImportClusterResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ImportCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String gcsUri = "example-gcs_uri";
    importCluster(projectId, locationId, clusterId, gcsUri);
  }

  /** Imports data from a Cloud Storage SQL file into an AlloyDB cluster. */
  public static void importCluster(
      String projectId, String locationId, String clusterId, String gcsUri) throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String name = ClusterName.of(projectId, locationId, clusterId).toString();
      ImportClusterRequest request =
          ImportClusterRequest.newBuilder()
              .setName(name)
              .setGcsUri(gcsUri)
              .setDatabase("postgres")
              .setSqlImportOptions(ImportClusterRequest.SqlImportOptions.newBuilder().build())
              .build();

      // Initiate the long-running import operation and wait for completion.
      ImportClusterResponse response = client.importClusterAsync(request).get();
      System.out.println(
          "Cluster imported successfully. Bytes downloaded: " + response.getBytesDownloaded());
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_import_cluster]