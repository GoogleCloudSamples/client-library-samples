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

// [START networksecurity_v1_networksecurity_backendauthenticationconfig_update]
import com.google.cloud.networksecurity.v1.BackendAuthenticationConfig;
import com.google.cloud.networksecurity.v1.NetworkSecurityClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateBackendAuthenticationConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String backendAuthenticationConfigId = "example-backend_authentication_config_id";
    updateBackendAuthenticationConfig(projectId, locationId, backendAuthenticationConfigId);
  }

  public static void updateBackendAuthenticationConfig(
      String projectId, String locationId, String backendAuthenticationConfigId) throws Exception {
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/backendAuthenticationConfigs/%s",
              projectId, locationId, backendAuthenticationConfigId);

      BackendAuthenticationConfig backendAuthenticationConfig =
          BackendAuthenticationConfig.newBuilder()
              .setName(name)
              .setDescription("Updated backend authentication config description")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      BackendAuthenticationConfig response =
          client
              .updateBackendAuthenticationConfigAsync(backendAuthenticationConfig, updateMask)
              .get(5, TimeUnit.MINUTES);

      System.out.println("Updated Backend Authentication Config: " + response.getName());
    }
  }
}
// [END networksecurity_v1_networksecurity_backendauthenticationconfig_update]