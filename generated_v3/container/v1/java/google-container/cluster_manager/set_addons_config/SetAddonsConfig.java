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

package com.google.cloud.container.v1;

// [START container_v1_clustermanager_set_addons_config]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.AddonsConfig;
import com.google.container.v1.Cluster;
import com.google.container.v1.DnsCacheConfig;
import com.google.container.v1.Operation;
import com.google.container.v1.SetAddonsConfigRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class SetAddonsConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    setAddonsConfig(projectId, locationId, clusterId);
  }

  public static void setAddonsConfig(String projectId, String locationId, String clusterId)
      throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String clusterName =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      // SetAddonsConfig replaces the full addons configuration.
      // Retrieve the current cluster to preserve existing settings.
      Cluster cluster = client.getCluster(clusterName);

      DnsCacheConfig dnsCacheConfig = DnsCacheConfig.newBuilder().setEnabled(true).build();
      AddonsConfig addonsConfig =
          cluster.getAddonsConfig().toBuilder().setDnsCacheConfig(dnsCacheConfig).build();

      SetAddonsConfigRequest request =
          SetAddonsConfigRequest.newBuilder()
              .setName(clusterName)
              .setAddonsConfig(addonsConfig)
              .build();

      Operation operation = client.setAddonsConfig(request);
      String operationName =
          String.format(
              "projects/%s/locations/%s/operations/%s", projectId, locationId, operation.getName());

      // Poll until the long-running operation finishes.
      while (operation.getStatus() != Operation.Status.DONE) {
        TimeUnit.SECONDS.sleep(5);
        operation = client.getOperation(operationName);
      }

      System.out.printf("Addons configuration updated. Operation status: %s%n", operation.getStatus());
    }
  }
}
// [END container_v1_clustermanager_set_addons_config]