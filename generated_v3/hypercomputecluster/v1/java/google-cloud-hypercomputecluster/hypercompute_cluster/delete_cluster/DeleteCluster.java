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

package com.google.cloud.hypercomputecluster.v1;

// [START hypercomputecluster_v1_hypercomputecluster_cluster_delete]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.hypercomputecluster.v1.HypercomputeClusterClient;
import com.google.cloud.hypercomputecluster.v1.HypercomputeClusterSettings;

import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    deleteCluster(projectId, locationId, clusterId);
  }

  public static void deleteCluster(String projectId, String locationId, String clusterId)
      throws Exception {
    HypercomputeClusterSettings.Builder settingsBuilder =
        HypercomputeClusterSettings.newHttpJsonBuilder();
    settingsBuilder
        .deleteClusterOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                    .setTotalTimeoutDuration(Duration.ofMinutes(30))
                    .build()));
    HypercomputeClusterSettings settings = settingsBuilder.build();
    try (HypercomputeClusterClient client = HypercomputeClusterClient.create(settings)) {
      String name =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      // Wait for the long-running operation to complete.
      client.deleteClusterAsync(name).get(30, TimeUnit.MINUTES);
      System.out.printf("Cluster deleted: %s%n", name);
    }
  }
}
// [END hypercomputecluster_v1_hypercomputecluster_cluster_delete]