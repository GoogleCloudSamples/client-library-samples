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

// [START alloydb_v1_alloydbadmin_switchover_cluster]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1.Cluster;
import com.google.cloud.alloydb.v1.ClusterName;
import com.google.cloud.alloydb.v1.SwitchoverClusterRequest;
import java.time.Duration;

public class SwitchoverCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String clusterId = "example-cluster";
    switchoverCluster(projectId, locationId, clusterId);
  }

  /** Promotes a secondary AlloyDB cluster to primary by performing a switchover. */
  public static void switchoverCluster(String projectId, String locationId, String clusterId)
      throws Exception {
    OperationTimedPollAlgorithm pollingAlgorithm =
        OperationTimedPollAlgorithm.create(
            RetrySettings.newBuilder()
                .setInitialRetryDelayDuration(Duration.ofSeconds(10))
                .setRetryDelayMultiplier(1.5)
                .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                .setInitialRpcTimeoutDuration(Duration.ZERO)
                .setRpcTimeoutMultiplier(1.0)
                .setMaxRpcTimeoutDuration(Duration.ZERO)
                .setTotalTimeoutDuration(Duration.ofMinutes(20))
                .build());

    AlloyDBAdminSettings.Builder settingsBuilder = AlloyDBAdminSettings.newBuilder();
    settingsBuilder.switchoverClusterOperationSettings().setPollingAlgorithm(pollingAlgorithm);

    try (AlloyDBAdminClient client = AlloyDBAdminClient.create(settingsBuilder.build())) {
      String name = ClusterName.of(projectId, locationId, clusterId).toString();

      SwitchoverClusterRequest request =
          SwitchoverClusterRequest.newBuilder()
              .setName(name)
              .build();

      Cluster response = client.switchoverClusterAsync(request).get();
      System.out.println("Resource ID: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      System.out.println("Creation Date: " + response.getCreateTime());
      System.out.println("Cluster Type: " + response.getClusterType());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END alloydb_v1_alloydbadmin_switchover_cluster]