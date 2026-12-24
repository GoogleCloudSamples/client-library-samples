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

// [START alloydb_v1_alloydbcsqladmin_restore_from_cloud_sql]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.alloydb.v1.AlloyDBCSQLAdminClient;
import com.google.cloud.alloydb.v1.AlloyDBCSQLAdminSettings;
import com.google.cloud.alloydb.v1.CloudSQLBackupRunSource;
import com.google.cloud.alloydb.v1.Cluster;
import com.google.cloud.alloydb.v1.RestoreFromCloudSQLRequest;
import java.util.concurrent.TimeUnit;
import org.threeten.bp.Duration;

public class RestoreFromCloudSql {

  public static void main(String[] args) throws Exception {
    String clusterId = "example-cluster-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String networkId = "example-network-id";
    String cloudsqlInstanceId = "example-cloudsql-instance-id";
    long backupRunId = 1234567890123L;
    restoreFromCloudSql(
        clusterId, projectId, locationId, networkId, cloudsqlInstanceId, backupRunId);
  }

  /** Restores an AlloyDB cluster from a Cloud SQL backup run. */
  public static void restoreFromCloudSql(
      String clusterId,
      String projectId,
      String locationId,
      String networkId,
      String cloudsqlInstanceId,
      long backupRunId)
      throws Exception {
    AlloyDBCSQLAdminSettings.Builder settingsBuilder = AlloyDBCSQLAdminSettings.newBuilder();
    settingsBuilder
        .restoreFromCloudSQLOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelay(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelay(Duration.ofSeconds(45))
                    .setTotalTimeout(Duration.ofHours(1))
                    .build()));

    try (AlloyDBCSQLAdminClient client =
        AlloyDBCSQLAdminClient.create(settingsBuilder.build())) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      Cluster.NetworkConfig networkConfig =
          Cluster.NetworkConfig.newBuilder()
              .setNetwork(String.format("projects/%s/global/networks/%s", projectId, networkId))
              .build();

      Cluster cluster = Cluster.newBuilder().setNetworkConfig(networkConfig).build();

      CloudSQLBackupRunSource cloudsqlBackupRunSource =
          CloudSQLBackupRunSource.newBuilder()
              .setProject(projectId)
              .setInstanceId(cloudsqlInstanceId)
              .setBackupRunId(backupRunId)
              .build();

      RestoreFromCloudSQLRequest request =
          RestoreFromCloudSQLRequest.newBuilder()
              .setParent(parent)
              .setClusterId(clusterId)
              .setCluster(cluster)
              .setCloudsqlBackupRunSource(cloudsqlBackupRunSource)
              .build();

      // Long-running operation; wait for cluster restoration to complete.
      Cluster response = client.restoreFromCloudSQLAsync(request).get(1, TimeUnit.HOURS);
      System.out.println("Restored cluster: " + response.getName());
    }
  }
}
// [END alloydb_v1_alloydbcsqladmin_restore_from_cloud_sql]