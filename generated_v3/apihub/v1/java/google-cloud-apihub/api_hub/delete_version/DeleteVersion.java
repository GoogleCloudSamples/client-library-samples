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

// [START apihub_v1_apihub_version_delete]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.VersionName;
import java.io.IOException;

public class DeleteVersion {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String apiId = "example-api_id";
    String versionId = "example-version_id";
    deleteVersion(projectId, locationId, apiId, versionId);
  }

  public static void deleteVersion(
      String projectId, String locationId, String apiId, String versionId) throws Exception {
    try (ApiHubClient client = ApiHubClient.create()) {
      // Underlying specs, operations, definitions, and linked deployments must be deleted
      // before deleting the version.
      String name = VersionName.of(projectId, locationId, apiId, versionId).toString();
      client.deleteVersion(name);
      System.out.println("Deleted version: " + name);
    }
  }
}
// [END apihub_v1_apihub_version_delete]