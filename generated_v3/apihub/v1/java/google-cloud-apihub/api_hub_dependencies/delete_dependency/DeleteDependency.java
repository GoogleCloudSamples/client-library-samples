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

// [START apihub_v1_apihubdependencies_dependency_delete]
import com.google.cloud.apihub.v1.ApiHubDependenciesClient;
import com.google.cloud.apihub.v1.DependencyName;
import java.io.IOException;

public class DeleteDependency {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dependencyId = "example-dependency-id";
    deleteDependency(projectId, locationId, dependencyId);
  }

  public static void deleteDependency(String projectId, String locationId, String dependencyId)
      throws Exception {
    try (ApiHubDependenciesClient client = ApiHubDependenciesClient.create()) {
      String name = DependencyName.of(projectId, locationId, dependencyId).toString();
      client.deleteDependency(name);
      System.out.printf("Deleted dependency: %s%n", name);
    }
  }
}
// [END apihub_v1_apihubdependencies_dependency_delete]