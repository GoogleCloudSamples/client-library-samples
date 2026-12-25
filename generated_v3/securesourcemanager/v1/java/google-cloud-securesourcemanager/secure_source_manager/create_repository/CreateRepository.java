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

// [START securesourcemanager_v1_securesourcemanager_repository_create]
import com.google.cloud.securesourcemanager.v1.Repository;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateRepository {

  public static void main(String[] args) throws Exception {
    String locationId = "us-central1";
    String projectId = "example-project-id";
    String repositoryId = "example-repository-id";
    String instanceId = "example-instance-id";
    createRepository(locationId, projectId, repositoryId, instanceId);
  }

  public static void createRepository(
      String locationId, String projectId, String repositoryId, String instanceId)
      throws Exception {
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newBuilder()
            .setEndpoint(
                String.format("securesourcemanager.%s.rep.googleapis.com:443", locationId))
            .build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      Repository repository =
          Repository.newBuilder()
              .setInstance(
                  String.format(
                      "projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId))
              .setDescription("Example repository")
              .build();

      // CreateRepository is a long-running operation; wait for it to complete.
      Repository response =
          client.createRepositoryAsync(parent, repository, repositoryId).get(5, TimeUnit.MINUTES);

      System.out.println("Created repository: " + response.getName());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_repository_create]