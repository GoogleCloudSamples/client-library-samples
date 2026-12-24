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

// [START apihub_v1_apihub_externalapi_update]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.ExternalApi;
import com.google.cloud.apihub.v1.ExternalApiName;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateExternalApi {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String externalApiId = "example-external-api-id";
    updateExternalApi(projectId, locationId, externalApiId);
  }

  public static void updateExternalApi(String projectId, String locationId, String externalApiId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ApiHubClient client = ApiHubClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();
      ExternalApi externalApi =
          ExternalApi.newBuilder()
              .setName(ExternalApiName.of(projectId, locationId, externalApiId).toString())
              .setDisplayName("Updated External API Name")
              .build();

      ExternalApi response = client.updateExternalApi(externalApi, updateMask);
      System.out.println("Updated external API: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    }
  }
}
// [END apihub_v1_apihub_externalapi_update]