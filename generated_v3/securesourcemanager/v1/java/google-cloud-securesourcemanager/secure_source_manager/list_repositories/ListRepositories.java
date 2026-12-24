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

package com.google.cloud.securesourcemanager.v1;

// [START securesourcemanager_v1_securesourcemanager_repositories_list]
import com.google.cloud.securesourcemanager.v1.ListRepositoriesRequest;
import com.google.cloud.securesourcemanager.v1.Repository;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;

public class ListRepositories {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    listRepositories(projectId, locationId, instanceId);
  }

  /** Lists Secure Source Manager repositories in a project, location, and instance. */
  public static void listRepositories(String projectId, String locationId, String instanceId)
      throws Exception {
    SecureSourceManagerSettings settings = SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String instance =
          String.format(
              "projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId);

      ListRepositoriesRequest request =
          ListRepositoriesRequest.newBuilder()
              .setParent(parent)
              .setInstance(instance)
              .build();

      for (Repository repository : client.listRepositories(request).iterateAll()) {
        System.out.println("Repository: " + repository.getName());
      }
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_repositories_list]