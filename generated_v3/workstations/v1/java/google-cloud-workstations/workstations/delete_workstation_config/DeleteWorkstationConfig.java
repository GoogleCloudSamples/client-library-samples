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

// [START workstations_v1_workstations_workstationconfig_delete]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.longrunning.OperationSnapshot;
import com.google.api.gax.rpc.ApiExceptionFactory;
import com.google.api.gax.rpc.StatusCode;
import com.google.cloud.workstations.v1.DeleteWorkstationConfigRequest;
import com.google.cloud.workstations.v1.OperationMetadata;
import com.google.cloud.workstations.v1.WorkstationConfig;
import com.google.cloud.workstations.v1.WorkstationConfigName;
import com.google.cloud.workstations.v1.WorkstationsClient;

public class DeleteWorkstationConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String workstationClusterId = "example-workstation_cluster_id";
    String workstationConfigId = "example-workstation_config_id";
    deleteWorkstationConfig(projectId, locationId, workstationClusterId, workstationConfigId);
  }

  public static void deleteWorkstationConfig(
      String projectId,
      String locationId,
      String workstationClusterId,
      String workstationConfigId)
      throws Exception {
    try (WorkstationsClient client = WorkstationsClient.create()) {
      String name =
          WorkstationConfigName.of(
                  projectId, locationId, workstationClusterId, workstationConfigId)
              .toString();

      DeleteWorkstationConfigRequest request =
          DeleteWorkstationConfigRequest.newBuilder().setName(name).build();

      OperationFuture<WorkstationConfig, OperationMetadata> operation =
          client.deleteWorkstationConfigAsync(request);
      OperationSnapshot snapshot = operation.getPollingFuture().get();
      if (!snapshot.getErrorCode().getCode().equals(StatusCode.Code.OK)) {
        throw ApiExceptionFactory.createException(
            "Operation with name \""
                + snapshot.getName()
                + "\" failed with status = "
                + snapshot.getErrorCode()
                + " and message = "
                + snapshot.getErrorMessage(),
            null,
            snapshot.getErrorCode(),
            false);
      }
      System.out.println("Deleted workstation configuration: " + name);
    }
  }
}
// [END workstations_v1_workstations_workstationconfig_delete]