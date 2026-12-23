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

// [START alloydb_v1_alloydbadmin_restore_cluster]
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.BackupName;
import com.google.cloud.alloydb.v1.BackupSource;
import com.google.cloud.alloydb.v1.Cluster;
import com.google.cloud.alloydb.v1.LocationName;
import com.google.cloud.alloydb.v1.RestoreClusterRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class RestoreCluster {

  public static void main(String[] args) throws Exception {
    String clusterId = "example-cluster_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String backupId = "example-backup_id";
    restoreCluster(clusterId, projectId, locationId, backupId);
  }

  public static void restoreCluster(
      String clusterId, String projectId, String locationId, String backupId) throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      Cluster cluster =
          Cluster.newBuilder()
              .setDisplayName("Restored Cluster")
              .setNetworkConfig(
                  Cluster.NetworkConfig.newBuilder()
                      .setNetwork("projects/" + projectId + "/global/networks/default")
                      .build())
              .build();

      RestoreClusterRequest request =
          RestoreClusterRequest.newBuilder()
              .setParent(parent)
              .setClusterId(clusterId)
              .setCluster(cluster)
              .setBackupSource(
                  BackupSource.newBuilder()
                      .setBackupName(BackupName.of(projectId, locationId, backupId).toString())
                      .build())
              .build();

      // RestoreCluster is a long-running operation; wait for it to complete.
      Cluster response = client.restoreClusterAsync(request).get();
      System.out.println("Restored cluster: " + response.getName());
    }
  }
}
// [END alloydb_v1_alloydbadmin_restore_cluster]