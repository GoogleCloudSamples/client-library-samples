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

package com.google.cloud.apihub.v1;

// [START apihub_v1_apihubcurate_curation_get]
import com.google.cloud.apihub.v1.ApiHubCurateClient;
import com.google.cloud.apihub.v1.Curation;
import com.google.cloud.apihub.v1.CurationName;

public class GetCuration {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String curationId = "example-curation_id";
    getCuration(projectId, locationId, curationId);
  }

  /**
   * Retrieves a curation resource from API Hub and prints its details.
   *
   * @param projectId Google Cloud project ID.
   * @param locationId Google Cloud region for the API Hub instance.
   * @param curationId Identifier of the curation resource.
   */
  public static void getCuration(String projectId, String locationId, String curationId)
      throws Exception {
    // Initialize client that will be closed when the block finishes.
    try (ApiHubCurateClient client = ApiHubCurateClient.create()) {
      String name = CurationName.of(projectId, locationId, curationId).toString();
      Curation response = client.getCuration(name);

      System.out.println("Resource ID: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      System.out.println("Creation Date: " + response.getCreateTime().getSeconds());
      System.out.println("Description: " + response.getDescription());
      System.out.println("Last Execution State: " + response.getLastExecutionState());
    }
  }
}
// [END apihub_v1_apihubcurate_curation_get]