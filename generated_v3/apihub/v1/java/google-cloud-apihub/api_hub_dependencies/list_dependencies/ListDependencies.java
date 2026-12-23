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

// [START apihub_v1_apihubdependencies_dependencies_list]
import com.google.cloud.apihub.v1.ApiHubDependenciesClient;
import com.google.cloud.apihub.v1.Dependency;
import com.google.cloud.apihub.v1.LocationName;
import java.io.IOException;

public class ListDependencies {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listDependencies(projectId, locationId);
  }

  public static void listDependencies(String projectId, String locationId) throws Exception {
    try (ApiHubDependenciesClient client = ApiHubDependenciesClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      for (Dependency dependency : client.listDependencies(parent).iterateAll()) {
        System.out.println("Dependency name: " + dependency.getName());
        System.out.println("Consumer: " + dependency.getConsumer().getDisplayName());
        System.out.println("Supplier: " + dependency.getSupplier().getDisplayName());
      }
    }
  }
}
// [END apihub_v1_apihubdependencies_dependencies_list]