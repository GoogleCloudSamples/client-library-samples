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

// [START gkehub_v1_gkehub_scope_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.gkehub.v1.GkeHubClient;
import com.google.cloud.gkehub.v1.Scope;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateScope {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String scopeId = "example-scope-id";
    createScope(projectId, locationId, scopeId);
  }

  public static void createScope(String projectId, String locationId, String scopeId)
      throws Exception {
    try (GkeHubClient client = GkeHubClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      Scope scope = Scope.newBuilder().build();

      // CreateScope is a long-running operation; wait for it to complete.
      Scope response = client.createScopeAsync(parent, scope, scopeId).get();
      System.out.println("Scope created successfully: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Verify the scope ID is unique or inspect the existing scope: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateScope request failed for scope "
              + scopeId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof ApiException) {
        ApiException cause = (ApiException) e.getCause();
        System.err.println(
            "Error: CreateScope request failed for scope "
                + scopeId
                + " in project "
                + projectId
                + " and location "
                + locationId
                + ": "
                + cause.getMessage());
      } else {
        System.err.println(
            "Error: CreateScope operation failed for scope "
                + scopeId
                + " in project "
                + projectId
                + " and location "
                + locationId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: CreateScope operation interrupted for scope "
              + scopeId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to initialize GkeHubClient: " + e.getMessage());
    }
  }
}
// [END gkehub_v1_gkehub_scope_create]