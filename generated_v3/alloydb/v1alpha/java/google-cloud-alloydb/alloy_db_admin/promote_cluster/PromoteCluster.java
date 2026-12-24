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

// [START alloydb_v1alpha_alloydbadmin_promote_cluster]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1alpha.Cluster;
import com.google.cloud.alloydb.v1alpha.ClusterName;
import com.google.cloud.alloydb.v1alpha.PromoteClusterRequest;
import java.util.concurrent.TimeUnit;
import org.threeten.bp.Duration;

public class PromoteCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    promoteCluster(projectId, locationId, clusterId);
  }

  /** Promotes an AlloyDB secondary cluster to a standalone primary cluster. */
  public static void promoteCluster(String projectId, String locationId, String clusterId)
      throws Exception {
    OperationTimedPollAlgorithm pollingAlgorithm =
        OperationTimedPollAlgorithm.create(
            RetrySettings.newBuilder()
                .setInitialRetryDelay(Duration.ofSeconds(5))
                .setRetryDelayMultiplier(1.5)
                .setMaxRetryDelay(Duration.ofSeconds(45))
                .setInitialRpcTimeout(Duration.ZERO)
                .setRpcTimeoutMultiplier(1.0)
                .setMaxRpcTimeout(Duration.ZERO)
                .setTotalTimeout(Duration.ofMinutes(20))
                .build());

    AlloyDBAdminSettings.Builder settingsBuilder = AlloyDBAdminSettings.newBuilder();
    settingsBuilder.promoteClusterOperationSettings().setPollingAlgorithm(pollingAlgorithm);

    try (AlloyDBAdminClient client = AlloyDBAdminClient.create(settingsBuilder.build())) {
      String name = ClusterName.of(projectId, locationId, clusterId).toString();
      PromoteClusterRequest request =
          PromoteClusterRequest.newBuilder().setName(name).build();

      // Promoting a secondary cluster to primary is a long-running operation.
      Cluster cluster = client.promoteClusterAsync(request).get(20, TimeUnit.MINUTES);
      System.out.println("Cluster promoted successfully: " + cluster.getName());
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_promote_cluster]