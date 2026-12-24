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

// [START apihub_v1_apihubdependencies_dependency_update]
import com.google.cloud.apihub.v1.ApiHubDependenciesClient;
import com.google.cloud.apihub.v1.Dependency;
import com.google.protobuf.FieldMask;

public class UpdateDependency {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dependencyId = "example-dependency_id";
    updateDependency(projectId, locationId, dependencyId);
  }

  public static void updateDependency(String projectId, String locationId, String dependencyId)
      throws Exception {
    try (ApiHubDependenciesClient client = ApiHubDependenciesClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      Dependency dependency =
          Dependency.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/dependencies/%s",
                      projectId, locationId, dependencyId))
              .setDescription("Updated description for this dependency")
              .build();

      Dependency response = client.updateDependency(dependency, updateMask);
      System.out.println("Updated dependency: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    }
  }
}
// [END apihub_v1_apihubdependencies_dependency_update]