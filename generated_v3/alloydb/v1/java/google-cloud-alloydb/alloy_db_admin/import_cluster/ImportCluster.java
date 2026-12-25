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

// [START alloydb_v1_alloydbadmin_import_cluster]
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.ClusterName;
import com.google.cloud.alloydb.v1.ImportClusterRequest;
import com.google.cloud.alloydb.v1.ImportClusterResponse;

public class ImportCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String clusterId = "example-cluster-id";
    String gcsUri = "gs://example-bucket/example-file";
    importCluster(projectId, locationId, clusterId, gcsUri);
  }

  /** Imports data from a Cloud Storage SQL dump file into an AlloyDB cluster. */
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

      // ImportCluster is a long-running operation; wait for it to complete.
      ImportClusterResponse response = client.importClusterAsync(request).get();
      System.out.println("Bytes downloaded: " + response.getBytesDownloaded());
      System.out.println("Cluster imported: " + name);
    }
  }
}
// [END alloydb_v1_alloydbadmin_import_cluster]