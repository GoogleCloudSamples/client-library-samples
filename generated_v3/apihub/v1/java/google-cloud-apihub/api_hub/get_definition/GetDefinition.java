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

// [START apihub_v1_apihub_definition_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.Definition;
import com.google.cloud.apihub.v1.DefinitionName;
import java.io.IOException;

public class GetDefinition {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String apiId = "example-api_id";
    String versionId = "example-version_id";
    String definitionId = "example-definition_id";
    getDefinition(projectId, locationId, apiId, versionId, definitionId);
  }

  public static void getDefinition(
      String projectId,
      String locationId,
      String apiId,
      String versionId,
      String definitionId)
      throws Exception {
    // Initialize client that will be used to send requests.
    try (ApiHubClient client = ApiHubClient.create()) {
      String name =
          DefinitionName.of(projectId, locationId, apiId, versionId, definitionId).toString();

      Definition definition = client.getDefinition(name);

      System.out.println("Retrieved definition: " + definition.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the definition exists and the identifier is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetDefinition request failed for definition "
              + definitionId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END apihub_v1_apihub_definition_get]