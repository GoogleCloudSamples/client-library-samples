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

// [START securesourcemanager_v1_securesourcemanager_repository_update]
import com.google.cloud.securesourcemanager.v1.Repository;
import com.google.cloud.securesourcemanager.v1.RepositoryName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateRepository {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    updateRepository(projectId, locationId, repositoryId);
  }

  public static void updateRepository(String projectId, String locationId, String repositoryId)
      throws Exception {
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      Repository repository =
          Repository.newBuilder()
              .setName(RepositoryName.of(projectId, locationId, repositoryId).toString())
              .setDescription("Updated repository description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      Repository response =
          client.updateRepositoryAsync(repository, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Updated repository: " + response.getName());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_repository_update]