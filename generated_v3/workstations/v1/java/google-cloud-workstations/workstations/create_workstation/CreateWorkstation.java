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

// [START workstations_v1_workstations_workstation_create]
import com.google.cloud.workstations.v1.Workstation;
import com.google.cloud.workstations.v1.WorkstationConfigName;
import com.google.cloud.workstations.v1.WorkstationsClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateWorkstation {

  public static void main(String[] args) throws Exception {
    String workstationId = "example-workstation-id";
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String workstationClusterId = "example-workstation-cluster-id";
    String workstationConfigId = "example-workstation-config-id";
    createWorkstation(workstationId, projectId, locationId, workstationClusterId, workstationConfigId);
  }

  public static void createWorkstation(
      String workstationId,
      String projectId,
      String locationId,
      String workstationClusterId,
      String workstationConfigId)
      throws Exception {
    try (WorkstationsClient client = WorkstationsClient.create()) {
      String parent =
          WorkstationConfigName.of(
                  projectId, locationId, workstationClusterId, workstationConfigId)
              .toString();
      Workstation workstation =
          Workstation.newBuilder()
              .setDisplayName("Example Workstation")
              .build();

      // Wait for the workstation creation operation to complete.
      Workstation response =
          client.createWorkstationAsync(parent, workstation, workstationId).get(20, TimeUnit.MINUTES);
      System.out.println("Created workstation: " + response.getName());
    }
  }
}
// [END workstations_v1_workstations_workstation_create]