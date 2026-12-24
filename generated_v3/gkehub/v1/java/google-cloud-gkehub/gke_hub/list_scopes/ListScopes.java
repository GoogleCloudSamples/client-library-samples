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

// [START gkehub_v1_gkehub_scopes_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.gkehub.v1.GkeHubClient;
import com.google.cloud.gkehub.v1.Scope;

public class ListScopes {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    listScopes(projectId, locationId);
  }

  public static void listScopes(String projectId, String locationId) throws Exception {
    try (GkeHubClient client = GkeHubClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (Scope scope : client.listScopes(parent).iterateAll()) {
        System.out.println("Scope: " + scope.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListScopes request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END gkehub_v1_gkehub_scopes_list]