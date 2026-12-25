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

// [START alloydb_v1alpha_alloydbadmin_restore_cluster]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.BackupSource;
import com.google.cloud.alloydb.v1alpha.Cluster;
import com.google.cloud.alloydb.v1alpha.RestoreClusterRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class RestoreCluster {

  public static void main(String[] args) throws Exception {
    String clusterId = "example-cluster-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String backupId = "example-backup-id";
    String networkId = "example-network-id";
    restoreCluster(clusterId, projectId, locationId, backupId, networkId);
  }

  public static void restoreCluster(
      String clusterId,
      String projectId,
      String locationId,
      String backupId,
      String networkId)
      throws IOException, ExecutionException, InterruptedException {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      Cluster cluster =
          Cluster.newBuilder()
              .setNetwork(String.format("projects/%s/global/networks/%s", projectId, networkId))
              .build();
      String backupName =
          String.format("projects/%s/locations/%s/backups/%s", projectId, locationId, backupId);

      RestoreClusterRequest request =
          RestoreClusterRequest.newBuilder()
              .setParent(parent)
              .setClusterId(clusterId)
              .setCluster(cluster)
              .setBackupSource(BackupSource.newBuilder().setBackupName(backupName).build())
              .build();

      Cluster response = client.restoreClusterAsync(request).get();
      System.out.println("Restored cluster: " + response.getName());
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_restore_cluster]