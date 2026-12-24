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

// [START gkehub_v1_gkehub_scopenamespace_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.gkehub.v1.GkeHubClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteScopeNamespace {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String scopeId = "example-scope_id";
    String namespaceId = "example-namespace_id";
    deleteScopeNamespace(projectId, locationId, scopeId, namespaceId);
  }

  public static void deleteScopeNamespace(
      String projectId, String locationId, String scopeId, String namespaceId) throws Exception {
    try (GkeHubClient client = GkeHubClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/scopes/%s/namespaces/%s",
              projectId, locationId, scopeId, namespaceId);

      // DeleteScopeNamespace is a long-running operation; wait for it to complete.
      client.deleteScopeNamespaceAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Scope namespace deleted: " + name);
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteScopeNamespace request failed for namespace "
              + namespaceId
              + " in scope "
              + scopeId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: DeleteScopeNamespace operation failed for namespace "
              + namespaceId
              + " in scope "
              + scopeId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException | TimeoutException e) {
      System.err.println(
          "Error: DeleteScopeNamespace operation timed out or was interrupted for namespace "
              + namespaceId
              + " in scope "
              + scopeId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create GkeHubClient for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END gkehub_v1_gkehub_scopenamespace_delete]