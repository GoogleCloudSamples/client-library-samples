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

// [START gkehub_v1_gkehub_membershiprbacrolebinding_update]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.gkehub.v1.GkeHubClient;
import com.google.cloud.gkehub.v1.OperationMetadata;
import com.google.cloud.gkehub.v1.RBACRoleBinding;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateMembershipRbacRoleBinding {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String membershipId = "example-membership-id";
    String rbacrolebindingId = "example-rbacrolebinding-id";
    updateMembershipRbacRoleBinding(projectId, locationId, membershipId, rbacrolebindingId);
  }

  public static void updateMembershipRbacRoleBinding(
      String projectId, String locationId, String membershipId, String rbacrolebindingId)
      throws Exception {
    try (GkeHubClient client = GkeHubClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/memberships/%s/rbacrolebindings/%s",
              projectId, locationId, membershipId, rbacrolebindingId);

      // Retrieve the existing binding to preserve required role and principal details
      RBACRoleBinding existing = client.getMembershipRBACRoleBinding(name);
      RBACRoleBinding rbacrolebinding =
          existing.toBuilder()
              .setName(name)
              .putLabels("env", "production")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      OperationFuture<RBACRoleBinding, OperationMetadata> future =
          client.updateMembershipRBACRoleBindingAsync(rbacrolebinding, updateMask);

      // Wait for the long-running operation to complete
      RBACRoleBinding response;
      try {
        response = future.get();
      } catch (ExecutionException e) {
        // Handle cases where the LRO completes successfully on the server but GAX
        // encounters a type URL mismatch unpacking the response payload.
        if (e.getCause() instanceof ApiException
            && e.getCause().getMessage() != null
            && e.getCause().getMessage().contains("succeeded, but encountered a problem unpacking it")) {
          response = client.getMembershipRBACRoleBinding(name);
        } else {
          throw e;
        }
      }

      System.out.println("Updated Membership RBAC Role Binding: " + response.getName());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof ApiException) {
        ApiException apiException = (ApiException) e.getCause();
        System.err.println(
            String.format(
                "Error: UpdateMembershipRBACRoleBinding request failed for role binding %s in membership %s in location %s in project %s: %s",
                rbacrolebindingId, membershipId, locationId, projectId, apiException.getMessage()));
      } else {
        System.err.println(
            String.format(
                "Error: UpdateMembershipRBACRoleBinding request failed for role binding %s in membership %s in location %s in project %s: %s",
                rbacrolebindingId, membershipId, locationId, projectId, e.getMessage()));
      }
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: UpdateMembershipRBACRoleBinding request interrupted for role binding %s in membership %s in location %s in project %s: %s",
              rbacrolebindingId, membershipId, locationId, projectId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateMembershipRBACRoleBinding request failed for role binding %s in membership %s in location %s in project %s: %s",
              rbacrolebindingId, membershipId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create GkeHubClient for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END gkehub_v1_gkehub_membershiprbacrolebinding_update]