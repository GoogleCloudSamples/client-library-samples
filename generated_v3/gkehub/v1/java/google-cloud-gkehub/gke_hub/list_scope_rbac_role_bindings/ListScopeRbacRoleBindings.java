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

// [START gkehub_v1_gkehub_scoperbacrolebindings_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.gkehub.v1.GkeHubClient;
import com.google.cloud.gkehub.v1.RBACRoleBinding;

public class ListScopeRbacRoleBindings {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String scopeId = "example-scope-id";
    listScopeRbacRoleBindings(projectId, locationId, scopeId);
  }

  public static void listScopeRbacRoleBindings(
      String projectId, String locationId, String scopeId) throws Exception {
    try (GkeHubClient client = GkeHubClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/scopes/%s", projectId, locationId, scopeId);

      for (RBACRoleBinding binding : client.listScopeRBACRoleBindings(parent).iterateAll()) {
        System.out.println("Role binding: " + binding.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListScopeRBACRoleBindings failed for scope %s in location %s and project"
                  + " %s: %s",
              scopeId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END gkehub_v1_gkehub_scoperbacrolebindings_list]