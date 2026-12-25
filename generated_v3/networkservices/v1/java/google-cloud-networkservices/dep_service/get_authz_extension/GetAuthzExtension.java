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

package com.google.cloud.networkservices.v1;

// [START networkservices_v1_depservice_authzextension_get]
import com.google.cloud.networkservices.v1.AuthzExtension;
import com.google.cloud.networkservices.v1.DepServiceClient;

public class GetAuthzExtension {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String authzExtensionId = "example-authz-extension-id";
    getAuthzExtension(projectId, locationId, authzExtensionId);
  }

  public static void getAuthzExtension(
      String projectId, String locationId, String authzExtensionId) throws Exception {
    try (DepServiceClient client = DepServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/authzExtensions/%s",
              projectId, locationId, authzExtensionId);
      AuthzExtension response = client.getAuthzExtension(name);
      System.out.println("Retrieved AuthzExtension: " + response.getName());
    }
  }
}
// [END networkservices_v1_depservice_authzextension_get]