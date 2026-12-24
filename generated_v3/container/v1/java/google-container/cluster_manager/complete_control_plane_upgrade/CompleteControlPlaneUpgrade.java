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

// [START container_v1_clustermanager_complete_control_plane_upgrade]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.CompleteControlPlaneUpgradeRequest;
import com.google.container.v1.Operation;
import java.io.IOException;

public class CompleteControlPlaneUpgrade {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    completeControlPlaneUpgrade(projectId, locationId, clusterId);
  }

  /** Completes a rollback-safe control plane upgrade for a GKE cluster in the soak phase. */
  public static void completeControlPlaneUpgrade(
      String projectId, String locationId, String clusterId) throws IOException {
    // Initialize the client that will be used to send requests.
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      CompleteControlPlaneUpgradeRequest request =
          CompleteControlPlaneUpgradeRequest.newBuilder().setName(name).build();

      try {
        Operation operation = client.completeControlPlaneUpgrade(request);
        System.out.println("Operation Name: " + operation.getName());
        System.out.println("Operation Type: " + operation.getOperationType());
        System.out.println("Start Time: " + operation.getStartTime());
        System.out.println("Status: " + operation.getStatus());
      } catch (ApiException e) {
        System.err.printf(
            "error: failed to complete control plane upgrade for project=%s location=%s cluster=%s: %s%n",
            projectId, locationId, clusterId, e.getMessage());
        throw e;
      }
    }
  }
}
// [END container_v1_clustermanager_complete_control_plane_upgrade]