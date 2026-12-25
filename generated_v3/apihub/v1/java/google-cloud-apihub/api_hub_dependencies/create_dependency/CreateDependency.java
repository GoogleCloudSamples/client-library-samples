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

package com.google.cloud.apihub.v1;

// [START apihub_v1_apihubdependencies_dependency_create]
import com.google.cloud.apihub.v1.ApiHubDependenciesClient;
import com.google.cloud.apihub.v1.CreateDependencyRequest;
import com.google.cloud.apihub.v1.Dependency;
import com.google.cloud.apihub.v1.DependencyEntityReference;
import java.io.IOException;

public class CreateDependency {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dependencyId = "example-dependency-id";
    createDependency(projectId, locationId, dependencyId);
  }

  public static void createDependency(String projectId, String locationId, String dependencyId)
      throws IOException {
    try (ApiHubDependenciesClient client = ApiHubDependenciesClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      DependencyEntityReference consumer =
          DependencyEntityReference.newBuilder()
              .setOperationResourceName(
                  String.format(
                      "projects/%s/locations/%s/apis/example-consumer-api/versions/example-v1/operations/example-consumer-op",
                      projectId, locationId))
              .build();

      DependencyEntityReference supplier =
          DependencyEntityReference.newBuilder()
              .setOperationResourceName(
                  String.format(
                      "projects/%s/locations/%s/apis/example-supplier-api/versions/example-v1/operations/example-supplier-op",
                      projectId, locationId))
              .build();

      Dependency dependency =
          Dependency.newBuilder()
              .setConsumer(consumer)
              .setSupplier(supplier)
              .setDescription("Tracks dependency relationship between operations")
              .build();

      CreateDependencyRequest request =
          CreateDependencyRequest.newBuilder()
              .setParent(parent)
              .setDependencyId(dependencyId)
              .setDependency(dependency)
              .build();

      Dependency response = client.createDependency(request);
      System.out.println("Created dependency: " + response.getName());
    }
  }
}
// [END apihub_v1_apihubdependencies_dependency_create]