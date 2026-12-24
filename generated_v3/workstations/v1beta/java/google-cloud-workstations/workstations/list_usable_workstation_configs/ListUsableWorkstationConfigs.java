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

// [START workstations_v1beta_workstations_usableworkstationconfigs_list]
import com.google.cloud.workstations.v1beta.WorkstationClusterName;
import com.google.cloud.workstations.v1beta.WorkstationConfig;
import com.google.cloud.workstations.v1beta.WorkstationsClient;
import java.io.IOException;

public class ListUsableWorkstationConfigs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String workstationClusterId = "example-workstation_cluster_id";
    listUsableWorkstationConfigs(projectId, locationId, workstationClusterId);
  }

  public static void listUsableWorkstationConfigs(
      String projectId, String locationId, String workstationClusterId) throws IOException {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (WorkstationsClient client = WorkstationsClient.create()) {
      String parent =
          WorkstationClusterName.of(projectId, locationId, workstationClusterId).toString();

      // Retrieve all workstation configurations the caller has permission to use.
      for (WorkstationConfig config : client.listUsableWorkstationConfigs(parent).iterateAll()) {
        System.out.println("Workstation configuration name: " + config.getName());
      }
    }
  }
}
// [END workstations_v1beta_workstations_usableworkstationconfigs_list]