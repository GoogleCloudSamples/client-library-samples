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

// [START osconfig_v1beta_osconfigservice_guestpolicy_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.osconfig.v1beta.GuestPolicies.GuestPolicy;
import com.google.cloud.osconfig.v1beta.GuestPolicyName;
import com.google.cloud.osconfig.v1beta.OsConfigServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateGuestPolicy {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project_id";
    String guestPolicyId = "example-guest_policy_id";
    updateGuestPolicy(projectId, guestPolicyId);
  }

  public static void updateGuestPolicy(String projectId, String guestPolicyId) throws IOException {
    try (OsConfigServiceClient client = OsConfigServiceClient.create()) {
      GuestPolicy guestPolicy =
          GuestPolicy.newBuilder()
              .setName(GuestPolicyName.of(projectId, guestPolicyId).toString())
              .setDescription("Updated guest policy description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      GuestPolicy response = client.updateGuestPolicy(guestPolicy, updateMask);
      System.out.println("Updated guest policy: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateGuestPolicy request failed for guest policy "
              + guestPolicyId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END osconfig_v1beta_osconfigservice_guestpolicy_update]