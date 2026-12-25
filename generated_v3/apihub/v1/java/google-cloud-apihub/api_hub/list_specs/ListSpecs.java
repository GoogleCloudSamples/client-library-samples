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

// [START apihub_v1_apihub_specs_list]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.Spec;
import com.google.cloud.apihub.v1.VersionName;

public class ListSpecs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String apiId = "example-api-id";
    String versionId = "example-version-id";
    listSpecs(projectId, locationId, apiId, versionId);
  }

  public static void listSpecs(String projectId, String locationId, String apiId, String versionId)
      throws Exception {
    // Initialize the client that will be used to send requests.
    try (ApiHubClient client = ApiHubClient.create()) {
      String parent = VersionName.of(projectId, locationId, apiId, versionId).toString();

      // List all specs associated with the specified API version.
      for (Spec spec : client.listSpecs(parent).iterateAll()) {
        System.out.println("Spec name: " + spec.getName());
        System.out.println("Display name: " + spec.getDisplayName());
      }
    }
  }
}
// [END apihub_v1_apihub_specs_list]