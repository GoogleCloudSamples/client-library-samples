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

// [START container_v1_clustermanager_set_maintenance_policy]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.Cluster;
import com.google.container.v1.DailyMaintenanceWindow;
import com.google.container.v1.GetClusterRequest;
import com.google.container.v1.GetOperationRequest;
import com.google.container.v1.MaintenancePolicy;
import com.google.container.v1.MaintenanceWindow;
import com.google.container.v1.Operation;
import com.google.container.v1.SetMaintenancePolicyRequest;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class SetMaintenancePolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    setMaintenancePolicy(projectId, locationId, clusterId);
  }

  public static void setMaintenancePolicy(String projectId, String locationId, String clusterId)
      throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String clusterName =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      // Fetch the existing cluster to obtain the resource version and prevent concurrent updates
      Cluster existingCluster =
          client.getCluster(GetClusterRequest.newBuilder().setName(clusterName).build());

      DailyMaintenanceWindow dailyWindow =
          DailyMaintenanceWindow.newBuilder()
              .setStartTime("04:00")
              .build();

      MaintenanceWindow window =
          MaintenanceWindow.newBuilder()
              .setDailyMaintenanceWindow(dailyWindow)
              .build();

      MaintenancePolicy.Builder policyBuilder =
          MaintenancePolicy.newBuilder()
              .setWindow(window);

      if (existingCluster.hasMaintenancePolicy()
          && !existingCluster.getMaintenancePolicy().getResourceVersion().isEmpty()) {
        policyBuilder.setResourceVersion(
            existingCluster.getMaintenancePolicy().getResourceVersion());
      }

      MaintenancePolicy maintenancePolicy = policyBuilder.build();

      SetMaintenancePolicyRequest request =
          SetMaintenancePolicyRequest.newBuilder()
              .setName(clusterName)
              .setMaintenancePolicy(maintenancePolicy)
              .build();

      Operation operation = client.setMaintenancePolicy(request);

      String operationName =
          operation.getName().startsWith("projects/")
              ? operation.getName()
              : String.format(
                  "projects/%s/locations/%s/operations/%s",
                  projectId, locationId, operation.getName());

      // Wait for the long-running operation to complete
      while (operation.getStatus() != Operation.Status.DONE) {
        TimeUnit.SECONDS.sleep(5);
        operation =
            client.getOperation(
                GetOperationRequest.newBuilder().setName(operationName).build());
      }

      System.out.printf(
          "Set maintenance policy on cluster %s with operation status: %s%n",
          clusterName, operation.getStatus());
    }
  }
}
// [END container_v1_clustermanager_set_maintenance_policy]