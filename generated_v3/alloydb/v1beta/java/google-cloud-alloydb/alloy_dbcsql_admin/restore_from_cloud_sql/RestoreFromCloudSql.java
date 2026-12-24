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

// [START alloydb_v1beta_alloydbcsqladmin_restore_from_cloud_sql]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.alloydb.v1beta.AlloyDBCSQLAdminClient;
import com.google.cloud.alloydb.v1beta.AlloyDBCSQLAdminSettings;
import com.google.cloud.alloydb.v1beta.CloudSQLBackupRunSource;
import com.google.cloud.alloydb.v1beta.Cluster;
import com.google.cloud.alloydb.v1beta.DatabaseVersion;
import com.google.cloud.alloydb.v1beta.RestoreFromCloudSQLRequest;
import java.time.Duration;

public class RestoreFromCloudSql {

  public static void main(String[] args) throws Exception {
    String clusterId = "example-cluster";
    String projectId = "example-project";
    String locationId = "example-region";
    String networkId = "example-network";
    String instanceId = "example-instance";
    long backupRunId = 1234567890L;
    restoreFromCloudSql(clusterId, projectId, locationId, networkId, instanceId, backupRunId);
  }

  /** Restores an AlloyDB cluster from a Cloud SQL backup run. */
  public static void restoreFromCloudSql(
      String clusterId,
      String projectId,
      String locationId,
      String networkId,
      String instanceId,
      long backupRunId)
      throws Exception {
    AlloyDBCSQLAdminSettings.Builder settingsBuilder = AlloyDBCSQLAdminSettings.newBuilder();
    settingsBuilder
        .restoreFromCloudSQLOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(30))
                    .setInitialRpcTimeoutDuration(Duration.ZERO)
                    .setRpcTimeoutMultiplier(1.0)
                    .setMaxRpcTimeoutDuration(Duration.ZERO)
                    .setTotalTimeoutDuration(Duration.ofMinutes(30))
                    .build()));

    try (AlloyDBCSQLAdminClient client =
        AlloyDBCSQLAdminClient.create(settingsBuilder.build())) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      Cluster.NetworkConfig networkConfig =
          Cluster.NetworkConfig.newBuilder()
              .setNetwork(String.format("projects/%s/global/networks/%s", projectId, networkId))
              .build();

      Cluster cluster =
          Cluster.newBuilder()
              .setDatabaseVersion(DatabaseVersion.POSTGRES_15)
              .setNetworkConfig(networkConfig)
              .build();

      CloudSQLBackupRunSource cloudsqlBackupRunSource =
          CloudSQLBackupRunSource.newBuilder()
              .setProject(projectId)
              .setInstanceId(instanceId)
              .setBackupRunId(backupRunId)
              .build();

      RestoreFromCloudSQLRequest request =
          RestoreFromCloudSQLRequest.newBuilder()
              .setParent(parent)
              .setClusterId(clusterId)
              .setCluster(cluster)
              .setCloudsqlBackupRunSource(cloudsqlBackupRunSource)
              .build();

      // RestoreFromCloudSQL is a long-running operation.
      Cluster response = client.restoreFromCloudSQLAsync(request).get();
      System.out.println("Resource ID: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      System.out.println("Creation Date: " + response.getCreateTime());
      System.out.println("Database Version: " + response.getDatabaseVersion());
      System.out.println("State: " + response.getState());
      System.out.println("UID: " + response.getUid());
    }
  }
}
// [END alloydb_v1beta_alloydbcsqladmin_restore_from_cloud_sql]