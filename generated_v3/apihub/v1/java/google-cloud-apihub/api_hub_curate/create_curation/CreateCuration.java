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

// [START apihub_v1_apihubcurate_curation_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.apihub.v1.ApiHubCurateClient;
import com.google.cloud.apihub.v1.ApplicationIntegrationEndpointDetails;
import com.google.cloud.apihub.v1.Curation;
import com.google.cloud.apihub.v1.Endpoint;

public class CreateCuration {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String curationId = "example-curation-id";
    String integrationId = "example-integration-id";
    String triggerId = "example-trigger-id";
    createCuration(projectId, locationId, curationId, integrationId, triggerId);
  }

  public static void createCuration(
      String projectId,
      String locationId,
      String curationId,
      String integrationId,
      String triggerId)
      throws Exception {
    try (ApiHubCurateClient client = ApiHubCurateClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      String integrationUri =
          String.format(
              "https://integrations.googleapis.com/v1/projects/%s/locations/%s/integrations/%s:execute",
              projectId, locationId, integrationId);

      ApplicationIntegrationEndpointDetails endpointDetails =
          ApplicationIntegrationEndpointDetails.newBuilder()
              .setUri(integrationUri)
              .setTriggerId(triggerId)
              .build();

      Endpoint endpoint =
          Endpoint.newBuilder()
              .setApplicationIntegrationEndpointDetails(endpointDetails)
              .build();

      Curation curation =
          Curation.newBuilder()
              .setDisplayName("API Curation")
              .setDescription("Curates API metadata using Application Integration")
              .setEndpoint(endpoint)
              .build();

      Curation response = client.createCuration(parent, curation, curationId);
      System.out.println("Created curation: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Provide a unique curation ID or verify the existing resource: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateCuration request failed for curation "
              + curationId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END apihub_v1_apihubcurate_curation_create]