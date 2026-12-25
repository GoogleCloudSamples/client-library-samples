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

// [START workstations_v1_workstations_workstationclusters_list]
import com.google.cloud.workstations.v1.WorkstationCluster;
import com.google.cloud.workstations.v1.WorkstationsClient;

public class ListWorkstationClusters {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listWorkstationClusters(projectId, locationId);
  }

  /**
   * Lists all workstation clusters in a Google Cloud project and location.
   */
  public static void listWorkstationClusters(String projectId, String locationId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests. Authentication is handled automatically
    // by Application Default Credentials.
    try (WorkstationsClient client = WorkstationsClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (WorkstationCluster cluster : client.listWorkstationClusters(parent).iterateAll()) {
        System.out.println("Found workstation cluster: " + cluster.getName());
      }
    }
  }
}
// [END workstations_v1_workstations_workstationclusters_list]