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

package com.google.cloud.servicedirectory.v1beta1;

// [START servicedirectory_v1beta1_registrationservice_namespace_update]
import com.google.cloud.servicedirectory.v1beta1.Namespace;
import com.google.cloud.servicedirectory.v1beta1.NamespaceName;
import com.google.cloud.servicedirectory.v1beta1.RegistrationServiceClient;
import com.google.protobuf.FieldMask;

public class UpdateNamespace {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String namespaceId = "example-namespace-id";
    updateNamespace(projectId, locationId, namespaceId);
  }

  public static void updateNamespace(String projectId, String locationId, String namespaceId)
      throws Exception {
    // Initialize the registration service client using Application Default Credentials.
    try (RegistrationServiceClient client = RegistrationServiceClient.create()) {
      Namespace namespace =
          Namespace.newBuilder()
              .setName(NamespaceName.of(projectId, locationId, namespaceId).toString())
              .putLabels("env", "production")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      Namespace response = client.updateNamespace(namespace, updateMask);
      System.out.println("Updated namespace: " + response.getName());
      System.out.println("Updated labels: " + response.getLabelsMap());
    }
  }
}
// [END servicedirectory_v1beta1_registrationservice_namespace_update]