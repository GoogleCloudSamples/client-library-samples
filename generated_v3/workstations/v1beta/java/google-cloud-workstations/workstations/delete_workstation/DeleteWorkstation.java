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

// [START workstations_v1beta_workstations_workstation_delete]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.longrunning.OperationSnapshot;
import com.google.api.gax.rpc.StatusCode;
import com.google.cloud.workstations.v1beta.OperationMetadata;
import com.google.cloud.workstations.v1beta.Workstation;
import com.google.cloud.workstations.v1beta.WorkstationName;
import com.google.cloud.workstations.v1beta.WorkstationsClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteWorkstation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String workstationClusterId = "example-workstation_cluster_id";
    String workstationConfigId = "example-workstation_config_id";
    String workstationId = "example-workstation_id";
    deleteWorkstation(projectId, locationId, workstationClusterId, workstationConfigId, workstationId);
  }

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
                  projectId,
                  locationId,
                  workstationClusterId,
                  workstationConfigId,
                  workstationId)
              .toString();

      // DeleteWorkstation is a long-running operation; wait for it to complete.
      OperationFuture<Workstation, OperationMetadata> operation =
          client.deleteWorkstationAsync(name);
      OperationSnapshot snapshot = operation.getPollingFuture().get();
      if (snapshot.getErrorCode() != null
          && snapshot.getErrorCode().getCode() != StatusCode.Code.OK) {
        throw new RuntimeException(
            "DeleteWorkstation operation failed: "
                + snapshot.getErrorCode()
                + " "
                + snapshot.getErrorMessage());
      }
      System.out.println("Deleted workstation: " + name);
    }
  }
}
// [END workstations_v1beta_workstations_workstation_delete]