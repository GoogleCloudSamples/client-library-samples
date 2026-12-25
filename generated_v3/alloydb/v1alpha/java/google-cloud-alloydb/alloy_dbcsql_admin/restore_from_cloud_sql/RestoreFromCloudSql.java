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

// [START alloydb_v1alpha_alloydbcsqladmin_restore_from_cloud_sql]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.alloydb.v1alpha.AlloyDBCSQLAdminClient;
import com.google.cloud.alloydb.v1alpha.AlloyDBCSQLAdminSettings;
import com.google.cloud.alloydb.v1alpha.CloudSQLBackupRunSource;
import com.google.cloud.alloydb.v1alpha.Cluster;
import com.google.cloud.alloydb.v1alpha.DatabaseVersion;
import com.google.cloud.alloydb.v1alpha.LocationName;
import com.google.cloud.alloydb.v1alpha.RestoreFromCloudSQLRequest;
import java.time.Instant;
import org.threeten.bp.Duration;

public class RestoreFromCloudSql {

  public static void main(String[] args) throws Exception {
    String clusterId = "example-cluster-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String networkId = "example-network-id";
    String instanceId = "example-instance-id";
    long backupRunId = 1234567890123L;
    restoreFromCloudSql(clusterId, projectId, locationId, networkId, instanceId, backupRunId);
  }

  // Restores an AlloyDB cluster from an existing Cloud SQL backup run.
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
                    .setInitialRetryDelay(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelay(Duration.ofSeconds(45))
                    .setTotalTimeout(Duration.ofMinutes(30))
                    .build()));
    try (AlloyDBCSQLAdminClient client = AlloyDBCSQLAdminClient.create(settingsBuilder.build())) {
      String parent = LocationName.of(projectId, locationId).toString();
      Cluster cluster =
          Cluster.newBuilder()
              .setDatabaseVersion(DatabaseVersion.POSTGRES_15)
              .setNetwork(String.format("projects/%s/global/networks/%s", projectId, networkId))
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

      Cluster response = client.restoreFromCloudSQLAsync(request).get();
      System.out.println("Cluster Name: " + response.getName());
      System.out.println(
          "Create Time: "
              + Instant.ofEpochSecond(
                  response.getCreateTime().getSeconds(), response.getCreateTime().getNanos()));
      System.out.println("Database Version: " + response.getDatabaseVersion());
      System.out.println("Display Name: " + response.getDisplayName());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END alloydb_v1alpha_alloydbcsqladmin_restore_from_cloud_sql]