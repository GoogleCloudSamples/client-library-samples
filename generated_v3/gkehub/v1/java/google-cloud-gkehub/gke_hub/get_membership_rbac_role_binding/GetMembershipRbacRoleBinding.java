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

package com.google.cloud.gkehub.v1;

// [START gkehub_v1_gkehub_membershiprbacrolebinding_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.gkehub.v1.GkeHubClient;
import com.google.cloud.gkehub.v1.RBACRoleBinding;

public class GetMembershipRbacRoleBinding {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String membershipId = "example-membership_id";
    String rbacrolebindingId = "example-rbacrolebinding_id";
    getMembershipRbacRoleBinding(projectId, locationId, membershipId, rbacrolebindingId);
  }

  public static void getMembershipRbacRoleBinding(
      String projectId, String locationId, String membershipId, String rbacrolebindingId)
      throws Exception {
    try (GkeHubClient client = GkeHubClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/memberships/%s/rbacrolebindings/%s",
              projectId, locationId, membershipId, rbacrolebindingId);

      try {
        RBACRoleBinding response = client.getMembershipRBACRoleBinding(name);
        System.out.println("Retrieved RBAC role binding: " + response.getName());
        System.out.println("User: " + response.getUser());
      } catch (ApiException e) {
        System.err.println(
            "Error: GetMembershipRBACRoleBinding request failed for role binding "
                + rbacrolebindingId
                + " on membership "
                + membershipId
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
// [END gkehub_v1_gkehub_membershiprbacrolebinding_get]