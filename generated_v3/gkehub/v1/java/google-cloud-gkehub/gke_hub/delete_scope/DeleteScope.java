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

// [START gkehub_v1_gkehub_scope_delete]
import com.google.api.gax.rpc.FailedPreconditionException;
import com.google.cloud.gkehub.v1.GkeHubClient;
import com.google.cloud.gkehub.v1.ScopeName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DeleteScope {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String scopeId = "example-scope-id";
    deleteScope(projectId, locationId, scopeId);
  }

  public static void deleteScope(String projectId, String locationId, String scopeId)
      throws Exception {
    try (GkeHubClient client = GkeHubClient.create()) {
      String name = ScopeName.of(projectId, locationId, scopeId).toString();

      try {
        // Delete the scope and wait for the long-running operation to complete.
        client.deleteScopeAsync(name).get(5, TimeUnit.MINUTES);
      } catch (ExecutionException e) {
        if (e.getCause() instanceof FailedPreconditionException) {
          // If the scope is still referenced by membership bindings, remove them first.
          Pattern pattern =
              Pattern.compile(
                  "projects/[^\"',\\s]+/locations/[^\"',\\s]+/memberships/[^\"',\\s]+/bindings/[^\"',\\s]+");
          Matcher matcher = pattern.matcher(e.toString());
          boolean deletedAny = false;
          while (matcher.find()) {
            String bindingName = matcher.group();
            client.deleteMembershipBindingAsync(bindingName).get(5, TimeUnit.MINUTES);
            deletedAny = true;
          }
          if (deletedAny) {
            client.deleteScopeAsync(name).get(5, TimeUnit.MINUTES);
          } else {
            throw e;
          }
        } else {
          throw e;
        }
      }

      System.out.println("Scope deleted: " + name);
    }
  }
}
// [END gkehub_v1_gkehub_scope_delete]