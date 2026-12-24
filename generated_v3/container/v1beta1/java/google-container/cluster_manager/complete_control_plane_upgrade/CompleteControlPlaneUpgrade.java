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

package com.google.cloud.container.v1beta1;

// [START container_v1beta1_clustermanager_complete_control_plane_upgrade]
import com.google.api.gax.rpc.FailedPreconditionException;
import com.google.cloud.container.v1beta1.ClusterManagerClient;
import com.google.container.v1beta1.CompleteControlPlaneUpgradeRequest;
import com.google.container.v1beta1.GetOperationRequest;
import com.google.container.v1beta1.Operation;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CompleteControlPlaneUpgrade {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    completeControlPlaneUpgrade(projectId, locationId, clusterId);
  }

  public static void completeControlPlaneUpgrade(
      String projectId, String locationId, String clusterId) throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      CompleteControlPlaneUpgradeRequest request =
          CompleteControlPlaneUpgradeRequest.newBuilder().setName(name).build();

      try {
        // Complete the control plane upgrade and poll the resulting operation until finished.
        Operation operation = client.completeControlPlaneUpgrade(request);
        String operationPath =
            operation.getName().startsWith("projects/")
                ? operation.getName()
                : String.format(
                    "projects/%s/locations/%s/operations/%s",
                    projectId, locationId, operation.getName());

        System.out.printf("Control plane upgrade initiated. Operation: %s%n", operation.getName());

        long deadline = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(30);
        while (operation.getStatus() != Operation.Status.DONE) {
          if (System.currentTimeMillis() > deadline) {
            throw new TimeoutException("Timed out waiting for control plane upgrade to complete.");
          }
          TimeUnit.SECONDS.sleep(10);
          GetOperationRequest getOperationRequest =
              GetOperationRequest.newBuilder().setName(operationPath).build();
          operation = client.getOperation(getOperationRequest);
        }

        System.out.printf(
            "Control plane upgrade completed for %s with status: %s%n",
            name, operation.getStatus());
      } catch (FailedPreconditionException e) {
        // The cluster must be in a rollback-safe upgrade state to complete step two.
        System.err.printf(
            "error: cluster %s in project %s location %s is not in a rollback-safe upgrade state: %s%n",
            clusterId, projectId, locationId, e.getMessage());
        throw e;
      }
    }
  }
}
// [END container_v1beta1_clustermanager_complete_control_plane_upgrade]