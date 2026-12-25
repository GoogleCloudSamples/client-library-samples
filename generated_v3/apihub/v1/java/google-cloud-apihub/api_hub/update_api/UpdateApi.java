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

// [START apihub_v1_apihub_api_update]
import com.google.cloud.apihub.v1.Api;
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.ApiName;
import com.google.protobuf.FieldMask;

public class UpdateApi {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String apiId = "example-api-id";
    updateApi(projectId, locationId, apiId);
  }

  /** Updates the description of an existing API resource in API Hub. */
  public static void updateApi(String projectId, String locationId, String apiId) throws Exception {
    try (ApiHubClient client = ApiHubClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      Api api =
          Api.newBuilder()
              .setName(ApiName.of(projectId, locationId, apiId).toString())
              .setDescription("Updated API description")
              .build();

      Api response = client.updateApi(api, updateMask);
      System.out.println("Updated API: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    }
  }
}
// [END apihub_v1_apihub_api_update]