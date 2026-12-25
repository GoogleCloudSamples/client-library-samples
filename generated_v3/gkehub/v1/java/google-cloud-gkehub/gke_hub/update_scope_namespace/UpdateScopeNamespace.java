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

// [START gkehub_v1_gkehub_scopenamespace_update]
import com.google.cloud.gkehub.v1.GkeHubClient;
import com.google.cloud.gkehub.v1.Namespace;
import com.google.protobuf.FieldMask;

public class UpdateScopeNamespace {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String scopeId = "example-scope_id";
    String namespaceId = "example-namespace_id";
    updateScopeNamespace(projectId, locationId, scopeId, namespaceId);
  }

  public static void updateScopeNamespace(
      String projectId, String locationId, String scopeId, String namespaceId) throws Exception {
    try (GkeHubClient client = GkeHubClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();
      Namespace scopeNamespace =
          Namespace.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/scopes/%s/namespaces/%s",
                      projectId, locationId, scopeId, namespaceId))
              .putLabels("env", "production")
              .build();

      Namespace response = client.updateScopeNamespaceAsync(scopeNamespace, updateMask).get();
      System.out.println("Updated fleet namespace: " + response.getName());
    }
  }
}
// [END gkehub_v1_gkehub_scopenamespace_update]