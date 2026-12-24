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

// [START networksecurity_v1_networksecurity_backendauthenticationconfig_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networksecurity.v1.NetworkSecurityClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteBackendAuthenticationConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String backendAuthenticationConfigId = "example-backend_authentication_config_id";
    deleteBackendAuthenticationConfig(projectId, locationId, backendAuthenticationConfigId);
  }

  public static void deleteBackendAuthenticationConfig(
      String projectId, String locationId, String backendAuthenticationConfigId)
      throws Exception {
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/backendAuthenticationConfigs/%s",
              projectId, locationId, backendAuthenticationConfigId);

      try {
        // DeleteBackendAuthenticationConfig is a long-running operation; wait for it to complete.
        client.deleteBackendAuthenticationConfigAsync(name).get(5, TimeUnit.MINUTES);
        System.out.println(
            "Backend authentication config deleted successfully: " + backendAuthenticationConfigId);
      } catch (ApiException e) {
        System.err.println(
            "Error: DeleteBackendAuthenticationConfig request failed for backend authentication"
                + " config "
                + backendAuthenticationConfigId
                + " in location "
                + locationId
                + " and project "
                + projectId
                + ": "
                + e.getMessage());
      }
    }
  }
}
// [END networksecurity_v1_networksecurity_backendauthenticationconfig_delete]