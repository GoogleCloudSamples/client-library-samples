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

// [START alloydb_v1beta_alloydbadmin_upgrade_cluster]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1beta.ClusterName;
import com.google.cloud.alloydb.v1beta.DatabaseVersion;
import com.google.cloud.alloydb.v1beta.UpgradeClusterRequest;
import com.google.cloud.alloydb.v1beta.UpgradeClusterResponse;
import org.threeten.bp.Duration;

public class UpgradeCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    upgradeCluster(projectId, locationId, clusterId);
  }

  public static void upgradeCluster(String projectId, String locationId, String clusterId)
      throws Exception {
    AlloyDBAdminSettings.Builder settingsBuilder = AlloyDBAdminSettings.newBuilder();
    settingsBuilder
        .upgradeClusterOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelay(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelay(Duration.ofSeconds(45))
                    .setTotalTimeout(Duration.ofMinutes(90))
                    .build()));

    try (AlloyDBAdminClient client = AlloyDBAdminClient.create(settingsBuilder.build())) {
      String name = ClusterName.of(projectId, locationId, clusterId).toString();
      DatabaseVersion version = DatabaseVersion.POSTGRES_15;

      UpgradeClusterRequest request =
          UpgradeClusterRequest.newBuilder()
              .setName(name)
              .setVersion(version)
              .build();

      // Long-running operation; wait for upgrade to complete.
      UpgradeClusterResponse response = client.upgradeClusterAsync(request).get();

      System.out.println("Cluster upgrade status: " + response.getStatus());
      System.out.println("Cluster upgrade message: " + response.getMessage());
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_upgrade_cluster]