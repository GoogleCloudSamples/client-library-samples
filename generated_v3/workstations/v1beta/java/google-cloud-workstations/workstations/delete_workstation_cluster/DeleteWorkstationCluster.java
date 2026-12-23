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

package com.google.cloud.workstations.v1beta;

// [START workstations_v1beta_workstations_workstationcluster_delete]
import com.google.cloud.workstations.v1beta.DeleteWorkstationClusterRequest;
import com.google.cloud.workstations.v1beta.WorkstationClusterName;
import com.google.cloud.workstations.v1beta.WorkstationsClient;
import com.google.longrunning.Operation;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteWorkstationCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String workstationClusterId = "example-workstation_cluster_id";
    deleteWorkstationCluster(projectId, locationId, workstationClusterId);
  }

  public static void deleteWorkstationCluster(
      String projectId, String locationId, String workstationClusterId) throws Exception {
    try (WorkstationsClient client = WorkstationsClient.create()) {
      String name =
          WorkstationClusterName.of(projectId, locationId, workstationClusterId).toString();
      DeleteWorkstationClusterRequest request =
          DeleteWorkstationClusterRequest.newBuilder().setName(name).build();

      // DeleteWorkstationCluster is a long-running operation; wait for it to complete.
      Operation operation = client.deleteWorkstationClusterCallable().call(request);
      long deadlineMillis = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(20);
      while (!operation.getDone()) {
        if (System.currentTimeMillis() > deadlineMillis) {
          throw new TimeoutException(
              "Timed out waiting for operation to complete: " + operation.getName());
        }
        Thread.sleep(10000);
        operation = client.getOperationsClient().getOperation(operation.getName());
      }
      if (operation.hasError()) {
        throw new RuntimeException(
            "DeleteWorkstationCluster failed: " + operation.getError().getMessage());
      }
      System.out.println("Deleted workstation cluster: " + name);
    }
  }
}
// [END workstations_v1beta_workstations_workstationcluster_delete]