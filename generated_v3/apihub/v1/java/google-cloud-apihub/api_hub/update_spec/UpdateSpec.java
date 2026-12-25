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

// [START apihub_v1_apihub_spec_update]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.Spec;
import com.google.cloud.apihub.v1.SpecName;
import com.google.protobuf.FieldMask;

public class UpdateSpec {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String apiId = "example-api_id";
    String versionId = "example-version_id";
    String specId = "example-spec_id";
    updateSpec(projectId, locationId, apiId, versionId, specId);
  }

  public static void updateSpec(
      String projectId, String locationId, String apiId, String versionId, String specId)
      throws Exception {
    // Initialize client that will be automatically closed after use
    try (ApiHubClient client = ApiHubClient.create()) {
      Spec spec =
          Spec.newBuilder()
              .setName(SpecName.of(projectId, locationId, apiId, versionId, specId).toString())
              .setDisplayName("Updated Spec Display Name")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      Spec response = client.updateSpec(spec, updateMask);
      System.out.println("Updated spec: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    }
  }
}
// [END apihub_v1_apihub_spec_update]