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

// [START apihub_v1_apihubcurate_curation_update]
import com.google.cloud.apihub.v1.ApiHubCurateClient;
import com.google.cloud.apihub.v1.Curation;
import com.google.cloud.apihub.v1.CurationName;
import com.google.protobuf.FieldMask;

public class UpdateCuration {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String curationId = "example-curation-id";
    updateCuration(projectId, locationId, curationId);
  }

  /** Updates the description of an existing curation resource in API Hub. */
  public static void updateCuration(String projectId, String locationId, String curationId)
      throws Exception {
    // Initialize the client with try-with-resources.
    try (ApiHubCurateClient client = ApiHubCurateClient.create()) {
      Curation curation =
          Curation.newBuilder()
              .setName(CurationName.of(projectId, locationId, curationId).toString())
              .setDescription("Updated curation description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      Curation response = client.updateCuration(curation, updateMask);
      System.out.println("Curation Name: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      System.out.println("Updated Description: " + response.getDescription());
    }
  }
}
// [END apihub_v1_apihubcurate_curation_update]