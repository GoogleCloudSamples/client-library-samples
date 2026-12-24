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

// [START apihub_v1_apihub_spec_get]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.Spec;
import com.google.cloud.apihub.v1.SpecName;

public class GetSpec {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String apiId = "example-api-id";
    String versionId = "example-version-id";
    String specId = "example-spec-id";
    getSpec(projectId, locationId, apiId, versionId, specId);
  }

  public static void getSpec(
      String projectId, String locationId, String apiId, String versionId, String specId)
      throws Exception {
    // Initialize the client to send requests. The client can be reused for multiple requests.
    try (ApiHubClient client = ApiHubClient.create()) {
      String name = SpecName.of(projectId, locationId, apiId, versionId, specId).toString();

      Spec response = client.getSpec(name);

      System.out.println("Spec name: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    }
  }
}
// [END apihub_v1_apihub_spec_get]