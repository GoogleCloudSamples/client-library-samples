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

// [START alloydb_v1beta_alloydbadmin_switchover_cluster]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1beta.Cluster;
import com.google.cloud.alloydb.v1beta.ClusterName;
import com.google.cloud.alloydb.v1beta.SwitchoverClusterRequest;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class SwitchoverCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    switchoverCluster(projectId, locationId, clusterId);
  }

  /**
   * Switches over a secondary AlloyDB cluster to become the primary cluster.
   */
  public static void switchoverCluster(String projectId, String locationId, String clusterId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    AlloyDBAdminSettings.Builder settingsBuilder = AlloyDBAdminSettings.newBuilder();
    settingsBuilder
        .switchoverClusterOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                    .setTotalTimeoutDuration(Duration.ofMinutes(20))
                    .build()));

    try (AlloyDBAdminClient client = AlloyDBAdminClient.create(settingsBuilder.build())) {
      String name = ClusterName.of(projectId, locationId, clusterId).toString();
      SwitchoverClusterRequest request =
          SwitchoverClusterRequest.newBuilder().setName(name).build();

      System.out.println("Switching over cluster: " + name);
      // Wait for the long-running operation to finish promotion of the secondary cluster.
      Cluster response = client.switchoverClusterAsync(request).get(20, TimeUnit.MINUTES);
      System.out.println("Resource ID: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      String createTime =
          response.hasCreateTime()
              ? Instant.ofEpochSecond(
                      response.getCreateTime().getSeconds(), response.getCreateTime().getNanos())
                  .toString()
              : "";
      System.out.println("Creation Date: " + createTime);
      System.out.println("Cluster Type: " + response.getClusterType());
      System.out.println("State: " + response.getState());
      System.out.println("UID: " + response.getUid());
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_switchover_cluster]