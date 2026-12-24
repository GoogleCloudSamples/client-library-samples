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

// [START networksecurity_v1_networksecurity_authorizationpolicy_update]
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateAuthorizationPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String authorizationPolicyId = "example-authorization-policy-id";
    updateAuthorizationPolicy(projectId, locationId, authorizationPolicyId);
  }

  public static void updateAuthorizationPolicy(
      String projectId, String locationId, String authorizationPolicyId) throws Exception {
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String policyName =
          String.format(
              "projects/%s/locations/%s/authorizationPolicies/%s",
              projectId, locationId, authorizationPolicyId);

      AuthorizationPolicy authorizationPolicy =
          AuthorizationPolicy.newBuilder()
              .setName(policyName)
              .setDescription("Updated authorization policy description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Initialize the update and wait for the long-running operation to complete.
      AuthorizationPolicy response =
          client.updateAuthorizationPolicyAsync(authorizationPolicy, updateMask).get();
      System.out.println("Updated authorization policy: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateAuthorizationPolicy request failed for authorization policy "
              + authorizationPolicyId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networksecurity_v1_networksecurity_authorizationpolicy_update]