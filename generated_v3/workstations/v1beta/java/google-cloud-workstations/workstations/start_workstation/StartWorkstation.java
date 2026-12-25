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

// [START workstations_v1beta_workstations_start_workstation]
import com.google.cloud.workstations.v1beta.StartWorkstationRequest;
import com.google.cloud.workstations.v1beta.Workstation;
import com.google.cloud.workstations.v1beta.WorkstationName;
import com.google.cloud.workstations.v1beta.WorkstationsClient;
import java.time.Instant;

public class StartWorkstation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String workstationClusterId = "example-workstation_cluster_id";
    String workstationConfigId = "example-workstation_config_id";
    String workstationId = "example-workstation_id";
    startWorkstation(projectId, locationId, workstationClusterId, workstationConfigId, workstationId);
  }

  /** Starts an existing Cloud Workstation and waits for the operation to complete. */
  public static void startWorkstation(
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

      StartWorkstationRequest request =
          StartWorkstationRequest.newBuilder().setName(name).build();

      // Wait for the long-running operation to complete.
      Workstation response = client.startWorkstationAsync(request).get();
      System.out.println("Resource ID: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      if (response.hasCreateTime()) {
        Instant createTime =
            Instant.ofEpochSecond(
                response.getCreateTime().getSeconds(), response.getCreateTime().getNanos());
        System.out.println("Creation Date: " + createTime);
      }
      System.out.println("Host: " + response.getHost());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END workstations_v1beta_workstations_start_workstation]