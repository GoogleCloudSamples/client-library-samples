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

// [START apihub_v1_apihubcurate_curation_delete]
import com.google.cloud.apihub.v1.ApiHubCurateClient;
import com.google.cloud.apihub.v1.CurationName;

public class DeleteCuration {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String curationId = "example-curation_id";
    deleteCuration(projectId, locationId, curationId);
  }

  public static void deleteCuration(String projectId, String locationId, String curationId)
      throws Exception {
    try (ApiHubCurateClient client = ApiHubCurateClient.create()) {
      String name = CurationName.of(projectId, locationId, curationId).toString();

      // Deletion fails if the curation is actively referenced by a plugin instance.
      client.deleteCuration(name);
      System.out.println("Deleted curation: " + name);
    }
  }
}
// [END apihub_v1_apihubcurate_curation_delete]