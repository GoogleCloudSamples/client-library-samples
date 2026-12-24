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

// [START apihub_v1_apihub_versions_list]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.ApiName;
import com.google.cloud.apihub.v1.Version;
import java.io.IOException;

public class ListVersions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String apiId = "example-api_id";
    listVersions(projectId, locationId, apiId);
  }

  /** Lists API versions for an API resource in API Hub. */
  public static void listVersions(String projectId, String locationId, String apiId)
      throws Exception {
    // Initialize client that will be automatically closed after use
    try (ApiHubClient client = ApiHubClient.create()) {
      String parent = ApiName.of(projectId, locationId, apiId).toString();

      for (Version version : client.listVersions(parent).iterateAll()) {
        System.out.println("Version name: " + version.getName());
        System.out.println("Display name: " + version.getDisplayName());
        if (version.hasCreateTime()) {
          System.out.println("Create time: " + version.getCreateTime().getSeconds());
        }
      }
    }
  }
}
// [END apihub_v1_apihub_versions_list]