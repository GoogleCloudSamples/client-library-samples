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

// [START gkehub_v1_gkehub_scoperbacrolebinding_delete]
import com.google.cloud.gkehub.v1.GkeHubClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteScopeRbacRoleBinding {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String scopeId = "example-scope_id";
    String rbacrolebindingId = "example-rbacrolebinding_id";
    deleteScopeRbacRoleBinding(projectId, locationId, scopeId, rbacrolebindingId);
  }

  public static void deleteScopeRbacRoleBinding(
      String projectId, String locationId, String scopeId, String rbacrolebindingId)
      throws Exception {
    try (GkeHubClient client = GkeHubClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/scopes/%s/rbacrolebindings/%s",
              projectId, locationId, scopeId, rbacrolebindingId);

      client.deleteScopeRBACRoleBindingAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Scope RBAC role binding deleted: " + name);
    }
  }
}
// [END gkehub_v1_gkehub_scoperbacrolebinding_delete]