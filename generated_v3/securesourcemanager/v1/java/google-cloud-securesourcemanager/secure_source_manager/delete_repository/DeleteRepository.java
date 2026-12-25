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

// [START securesourcemanager_v1_securesourcemanager_repository_delete]
import com.google.cloud.securesourcemanager.v1.RepositoryName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.util.concurrent.TimeUnit;

public class DeleteRepository {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location-id";
    String projectId = "example-project-id";
    String repositoryId = "example-repository-id";
    deleteRepository(locationId, projectId, repositoryId);
  }

  /** Deletes a Secure Source Manager repository. */
  public static void deleteRepository(String locationId, String projectId, String repositoryId)
      throws Exception {
    SecureSourceManagerSettings settings = SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String name = RepositoryName.of(projectId, locationId, repositoryId).toString();

      // DeleteRepository is a long-running operation; wait for completion.
      client.deleteRepositoryAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted repository: " + name);
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_repository_delete]