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

// [START apihub_v1_apihub_externalapi_create]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.ExternalApi;
import com.google.cloud.apihub.v1.LocationName;
import java.io.IOException;

public class CreateExternalApi {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String externalApiId = "example-external-api-id";
    createExternalApi(projectId, locationId, externalApiId);
  }

  public static void createExternalApi(
      String projectId, String locationId, String externalApiId) throws IOException {
    // Initialize client that will be closed when the try-with-resources block exits.
    try (ApiHubClient client = ApiHubClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      ExternalApi externalApi =
          ExternalApi.newBuilder()
              .setDisplayName("Sample External API")
              .setDescription("External API registered in API Hub")
              .build();

      ExternalApi response = client.createExternalApi(parent, externalApi, externalApiId);
      System.out.println("Created External API: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
    }
  }
}
// [END apihub_v1_apihub_externalapi_create]