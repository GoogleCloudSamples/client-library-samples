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

// [START networkservices_v1_depservice_authzextension_create]
import com.google.cloud.networkservices.v1.AuthzExtension;
import com.google.cloud.networkservices.v1.DepServiceClient;
import com.google.cloud.networkservices.v1.LoadBalancingScheme;
import com.google.cloud.networkservices.v1.WireFormat;
import com.google.protobuf.Duration;

public class CreateAuthzExtension {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String authzExtensionId = "example-authz-extension-id";
    String backendServiceName = "example-backend-service";
    createAuthzExtension(projectId, locationId, authzExtensionId, backendServiceName);
  }

  /** Creates an AuthzExtension resource in the specified project and location. */
  public static void createAuthzExtension(
      String projectId,
      String locationId,
      String authzExtensionId,
      String backendServiceName)
      throws Exception {
    try (DepServiceClient client = DepServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      AuthzExtension authzExtension =
          AuthzExtension.newBuilder()
              .setAuthority("example-ext-authz")
              .setService(
                  String.format(
                      "https://www.googleapis.com/compute/v1/projects/%s/regions/%s/backendServices/%s",
                      projectId, locationId, backendServiceName))
              .setTimeout(Duration.newBuilder().setSeconds(1).build())
              .setFailOpen(false)
              .setLoadBalancingScheme(LoadBalancingScheme.INTERNAL_MANAGED)
              .setWireFormat(WireFormat.EXT_PROC_GRPC)
              .build();

      AuthzExtension response =
          client.createAuthzExtensionAsync(parent, authzExtension, authzExtensionId).get();
      System.out.println("Created AuthzExtension: " + response.getName());
    }
  }
}
// [END networkservices_v1_depservice_authzextension_create]