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

package com.google.cloud.dataproc.v1;

// [START dataproc_v1_clustercontroller_diagnose_cluster]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.dataproc.v1.ClusterControllerClient;
import com.google.cloud.dataproc.v1.ClusterControllerSettings;
import com.google.cloud.dataproc.v1.DiagnoseClusterResults;
import java.util.concurrent.TimeUnit;
import org.threeten.bp.Duration;

public class DiagnoseCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String region = "example-region";
    String clusterName = "example-cluster_name";
    diagnoseCluster(projectId, region, clusterName);
  }

  public static void diagnoseCluster(String projectId, String region, String clusterName)
      throws Exception {
    // Dataproc requires the regional endpoint for non-global regions.
    ClusterControllerSettings.Builder settingsBuilder = ClusterControllerSettings.newBuilder();
    if (!"global".equals(region)) {
      settingsBuilder.setEndpoint(String.format("%s-dataproc.googleapis.com:443", region));
    }
    OperationTimedPollAlgorithm pollingAlgorithm =
        OperationTimedPollAlgorithm.create(
            RetrySettings.newBuilder()
                .setInitialRetryDelay(Duration.ofSeconds(5))
                .setRetryDelayMultiplier(1.5)
                .setMaxRetryDelay(Duration.ofSeconds(45))
                .setInitialRpcTimeout(Duration.ZERO)
                .setRpcTimeoutMultiplier(1.0)
                .setMaxRpcTimeout(Duration.ZERO)
                .setTotalTimeout(Duration.ofMinutes(10))
                .build());
    settingsBuilder.diagnoseClusterOperationSettings().setPollingAlgorithm(pollingAlgorithm);
    ClusterControllerSettings settings = settingsBuilder.build();

    try (ClusterControllerClient client = ClusterControllerClient.create(settings)) {
      // Trigger cluster diagnostics and wait for the long-running operation to complete.
      DiagnoseClusterResults response =
          client.diagnoseClusterAsync(projectId, region, clusterName).get(10, TimeUnit.MINUTES);

      System.out.printf("Diagnostic output Cloud Storage URI: %s%n", response.getOutputUri());
    }
  }
}
// [END dataproc_v1_clustercontroller_diagnose_cluster]