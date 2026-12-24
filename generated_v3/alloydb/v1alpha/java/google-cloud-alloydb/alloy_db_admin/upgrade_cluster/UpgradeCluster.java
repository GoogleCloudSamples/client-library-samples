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

// [START alloydb_v1alpha_alloydbadmin_upgrade_cluster]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1alpha.ClusterName;
import com.google.cloud.alloydb.v1alpha.DatabaseVersion;
import com.google.cloud.alloydb.v1alpha.UpgradeClusterRequest;
import com.google.cloud.alloydb.v1alpha.UpgradeClusterResponse;
import java.time.Duration;

public class UpgradeCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    upgradeCluster(projectId, locationId, clusterId);
  }

  public static void upgradeCluster(String projectId, String locationId, String clusterId)
      throws Exception {
    OperationTimedPollAlgorithm pollingAlgorithm =
        OperationTimedPollAlgorithm.create(
            RetrySettings.newBuilder()
                .setInitialRetryDelayDuration(Duration.ofSeconds(10))
                .setRetryDelayMultiplier(1.5)
                .setMaxRetryDelayDuration(Duration.ofSeconds(60))
                .setTotalTimeoutDuration(Duration.ofMinutes(60))
                .build());

    AlloyDBAdminSettings.Builder settingsBuilder = AlloyDBAdminSettings.newBuilder();
    settingsBuilder.upgradeClusterOperationSettings().setPollingAlgorithm(pollingAlgorithm);

    try (AlloyDBAdminClient client = AlloyDBAdminClient.create(settingsBuilder.build())) {
      String name = ClusterName.of(projectId, locationId, clusterId).toString();
      DatabaseVersion version = DatabaseVersion.POSTGRES_15;

      UpgradeClusterRequest request =
          UpgradeClusterRequest.newBuilder()
              .setName(name)
              .setVersion(version)
              .build();

      // UpgradeCluster is a long-running operation; wait for it to complete.
      UpgradeClusterResponse response = client.upgradeClusterAsync(request).get();

      System.out.println("Cluster upgrade completed for: " + name);
      System.out.println("Upgrade status: " + response.getStatus());
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_upgrade_cluster]