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

// [START osconfig_v1beta_osconfigservice_guestpolicy_delete]
import com.google.cloud.osconfig.v1beta.GuestPolicies.DeleteGuestPolicyRequest;
import com.google.cloud.osconfig.v1beta.GuestPolicyName;
import com.google.cloud.osconfig.v1beta.OsConfigServiceClient;

public class DeleteGuestPolicy {

  public static void main(String[] args) throws Exception {
    String guestPolicyId = "example-guest-policy-id";
    String projectId = "example-project-id";
    deleteGuestPolicy(guestPolicyId, projectId);
  }

  public static void deleteGuestPolicy(String guestPolicyId, String projectId) throws Exception {
    try (OsConfigServiceClient client = OsConfigServiceClient.create()) {
      String name = GuestPolicyName.of(projectId, guestPolicyId).toString();
      DeleteGuestPolicyRequest request =
          DeleteGuestPolicyRequest.newBuilder().setName(name).build();
      client.deleteGuestPolicy(request);
      System.out.println("Deleted guest policy: " + name);
    }
  }
}
// [END osconfig_v1beta_osconfigservice_guestpolicy_delete]