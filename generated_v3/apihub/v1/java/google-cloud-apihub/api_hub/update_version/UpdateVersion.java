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

// [START apihub_v1_apihub_version_update]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.Version;
import com.google.cloud.apihub.v1.VersionName;
import com.google.protobuf.FieldMask;

public class UpdateVersion {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String apiId = "example-api_id";
    String versionId = "example-version_id";
    updateVersion(projectId, locationId, apiId, versionId);
  }

  public static void updateVersion(
      String projectId, String locationId, String apiId, String versionId) throws Exception {
    try (ApiHubClient client = ApiHubClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      Version version =
          Version.newBuilder()
              .setName(VersionName.of(projectId, locationId, apiId, versionId).toString())
              .setDescription("Updated version description")
              .build();

      Version response = client.updateVersion(version, updateMask);
      System.out.println("Updated version: " + response.getName());
    }
  }
}
// [END apihub_v1_apihub_version_update]