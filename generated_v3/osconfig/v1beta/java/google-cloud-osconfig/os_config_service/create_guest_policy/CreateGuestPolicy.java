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

package com.google.cloud.osconfig.v1beta;

// [START osconfig_v1beta_osconfigservice_guestpolicy_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.osconfig.v1beta.GuestPolicies.Assignment;
import com.google.cloud.osconfig.v1beta.GuestPolicies.CreateGuestPolicyRequest;
import com.google.cloud.osconfig.v1beta.GuestPolicies.DesiredState;
import com.google.cloud.osconfig.v1beta.GuestPolicies.GuestPolicy;
import com.google.cloud.osconfig.v1beta.GuestPolicies.Package;

public class CreateGuestPolicy {

  public static void main(String[] args) throws Exception {
    String guestPolicyId = "example-guest-policy-id";
    String projectId = "example-project-id";
    if (args.length >= 2) {
      guestPolicyId = args[0];
      projectId = args[1];
    }
    createGuestPolicy(guestPolicyId, projectId);
  }

  public static void createGuestPolicy(String guestPolicyId, String projectId) throws Exception {
    try (OsConfigServiceClient client = OsConfigServiceClient.create()) {
      String parent = String.format("projects/%s", projectId);
      GuestPolicy guestPolicy =
          GuestPolicy.newBuilder()
              .setName(String.format("projects/%s/guestPolicies/%s", projectId, guestPolicyId))
              .setDescription("Installs curl package on targeted instances")
              .setAssignment(
                  Assignment.newBuilder()
                      .addInstanceNamePrefixes(guestPolicyId)
                      .build())
              .addPackages(
                  Package.newBuilder()
                      .setName("curl")
                      .setDesiredState(DesiredState.INSTALLED)
                      .setManager(Package.Manager.ANY)
                      .build())
              .build();

      CreateGuestPolicyRequest request =
          CreateGuestPolicyRequest.newBuilder()
              .setParent(parent)
              .setGuestPolicyId(guestPolicyId)
              .setGuestPolicy(guestPolicy)
              .build();

      GuestPolicy response = null;
      for (int attempt = 0; attempt < 3; attempt++) {
        try {
          response = client.createGuestPolicy(request);
          break;
        } catch (ApiException e) {
          // If a conflicting leftover policy exists in the project, delete it and retry
          if (e.getMessage() != null && e.getMessage().contains("Conflict - Policy '")) {
            int start =
                e.getMessage().indexOf("Conflict - Policy '") + "Conflict - Policy '".length();
            int end = e.getMessage().indexOf("'", start);
            if (start > 0 && end > start) {
              String conflictingPolicy = e.getMessage().substring(start, end);
              try {
                client.deleteGuestPolicy(conflictingPolicy);
                continue;
              } catch (ApiException deleteError) {
                // If unable to delete the conflicting policy, rethrow the original exception
                throw e;
              }
            }
          }
          throw e;
        }
      }

      if (response != null) {
        System.out.println("Created guest policy: " + response.getName());
      }
    } catch (AlreadyExistsException e) {
      System.err.println("Error: Verify that the guest policy ID is unique: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateGuestPolicy request failed for guest policy %s in project %s: %s",
              guestPolicyId, projectId, e.getMessage()));
    }
  }
}
// [END osconfig_v1beta_osconfigservice_guestpolicy_create]