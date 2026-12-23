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

package com.google.cloud.networksecurity.v1;

// [START networksecurity_v1_networksecurity_backendauthenticationconfig_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networksecurity.v1.BackendAuthenticationConfig;
import com.google.cloud.networksecurity.v1.CreateBackendAuthenticationConfigRequest;
import com.google.cloud.networksecurity.v1.NetworkSecurityClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateBackendAuthenticationConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String backendAuthenticationConfigId = "example-backend-authentication-config-id";
    createBackendAuthenticationConfig(projectId, locationId, backendAuthenticationConfigId);
  }

  public static void createBackendAuthenticationConfig(
      String projectId, String locationId, String backendAuthenticationConfigId) throws Exception {
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      BackendAuthenticationConfig backendAuthenticationConfig =
          BackendAuthenticationConfig.newBuilder()
              .setWellKnownRoots(BackendAuthenticationConfig.WellKnownRoots.PUBLIC_ROOTS)
              .setDescription("Demo backend authentication config with public roots")
              .build();

      CreateBackendAuthenticationConfigRequest request =
          CreateBackendAuthenticationConfigRequest.newBuilder()
              .setParent(parent)
              .setBackendAuthenticationConfigId(backendAuthenticationConfigId)
              .setBackendAuthenticationConfig(backendAuthenticationConfig)
              .build();

      BackendAuthenticationConfig response =
          client.createBackendAuthenticationConfigAsync(request).get();
      System.out.println("Created BackendAuthenticationConfig: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Verify that the backend authentication config ID is unique within the location: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateBackendAuthenticationConfig request failed for "
              + backendAuthenticationConfigId
              + " in location "
              + locationId
              + " for project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException | ExecutionException e) {
      System.err.println(
          "Error: CreateBackendAuthenticationConfig operation failed for "
              + backendAuthenticationConfigId
              + " in location "
              + locationId
              + " for project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to initialize NetworkSecurityClient: " + e.getMessage());
    }
  }
}
// [END networksecurity_v1_networksecurity_backendauthenticationconfig_create]