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

package com.google.cloud.servicedirectory.v1;

// [START servicedirectory_v1_registrationservice_namespace_update]
import com.google.cloud.servicedirectory.v1.Namespace;
import com.google.cloud.servicedirectory.v1.NamespaceName;
import com.google.cloud.servicedirectory.v1.RegistrationServiceClient;
import com.google.protobuf.FieldMask;

public class UpdateNamespace {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String namespaceId = "example-namespace_id";
    updateNamespace(projectId, locationId, namespaceId);
  }

  public static void updateNamespace(String projectId, String locationId, String namespaceId)
      throws Exception {
    try (RegistrationServiceClient client = RegistrationServiceClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();
      Namespace namespace =
          Namespace.newBuilder()
              .setName(NamespaceName.of(projectId, locationId, namespaceId).toString())
              .putLabels("env", "staging")
              .build();

      Namespace response = client.updateNamespace(namespace, updateMask);
      System.out.println("Updated namespace: " + response.getName());
    }
  }
}
// [END servicedirectory_v1_registrationservice_namespace_update]