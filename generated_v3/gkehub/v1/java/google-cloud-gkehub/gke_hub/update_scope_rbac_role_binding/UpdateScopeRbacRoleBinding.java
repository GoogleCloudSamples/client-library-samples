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

// [START gkehub_v1_gkehub_scoperbacrolebinding_update]
import com.google.cloud.gkehub.v1.GkeHubClient;
import com.google.cloud.gkehub.v1.RBACRoleBinding;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateScopeRbacRoleBinding {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String scopeId = "example-scope_id";
    String rbacrolebindingId = "example-rbacrolebinding_id";
    updateScopeRbacRoleBinding(projectId, locationId, scopeId, rbacrolebindingId);
  }

  public static void updateScopeRbacRoleBinding(
      String projectId, String locationId, String scopeId, String rbacrolebindingId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (GkeHubClient client = GkeHubClient.create()) {
      RBACRoleBinding rbacrolebinding =
          RBACRoleBinding.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/scopes/%s/rbacrolebindings/%s",
                      projectId, locationId, scopeId, rbacrolebindingId))
              .putLabels("env", "test")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      // Wait for the long-running operation to complete.
      RBACRoleBinding response =
          client.updateScopeRBACRoleBindingAsync(rbacrolebinding, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Updated Scope RBAC Role Binding: " + response.getName());
    }
  }
}
// [END gkehub_v1_gkehub_scoperbacrolebinding_update]