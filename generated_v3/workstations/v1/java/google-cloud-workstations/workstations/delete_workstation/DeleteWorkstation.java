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

package com.google.cloud.workstations.v1;

// [START workstations_v1_workstations_workstation_delete]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.longrunning.OperationSnapshot;
import com.google.api.gax.rpc.StatusCode;
import com.google.cloud.workstations.v1.OperationMetadata;
import com.google.cloud.workstations.v1.Workstation;
import com.google.cloud.workstations.v1.WorkstationName;
import com.google.cloud.workstations.v1.WorkstationsClient;

public class DeleteWorkstation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String workstationClusterId = "example-workstation_cluster_id";
    String workstationConfigId = "example-workstation_config_id";
    String workstationId = "example-workstation_id";
    deleteWorkstation(projectId, locationId, workstationClusterId, workstationConfigId, workstationId);
  }

  /** Deletes a Cloud Workstations workstation and waits for the operation to complete. */
  public static void deleteWorkstation(
      String projectId,
      String locationId,
      String workstationClusterId,
      String workstationConfigId,
      String workstationId)
      throws Exception {
    try (WorkstationsClient client = WorkstationsClient.create()) {
      String name =
          WorkstationName.of(
                  projectId, locationId, workstationClusterId, workstationConfigId, workstationId)
              .toString();

      OperationFuture<Workstation, OperationMetadata> future = client.deleteWorkstationAsync(name);
      OperationSnapshot snapshot = future.getPollingFuture().get();
      if (snapshot.getErrorCode() != null
          && snapshot.getErrorCode().getCode() != StatusCode.Code.OK) {
        System.err.printf(
            "error: failed to delete workstation %s (project=%s, location=%s, cluster=%s, config=%s): %s %s%n",
            workstationId,
            projectId,
            locationId,
            workstationClusterId,
            workstationConfigId,
            snapshot.getErrorCode().getCode(),
            snapshot.getErrorMessage());
        throw new IllegalStateException(
            "DeleteWorkstation operation failed: " + snapshot.getErrorMessage());
      }
      System.out.printf("Deleted workstation: %s%n", name);
    }
  }
}
// [END workstations_v1_workstations_workstation_delete]