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

// [START securesourcemanager_v1_securesourcemanager_fetch_blob]
import com.google.cloud.securesourcemanager.v1.FetchBlobRequest;
import com.google.cloud.securesourcemanager.v1.FetchBlobResponse;
import com.google.cloud.securesourcemanager.v1.RepositoryName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;

public class FetchBlob {

  public static void main(String[] args) throws Exception {
    String sha = "example-sha";
    String projectId = "example-project_id";
    String repositoryId = "example-repository_id";
    String locationId = "example-location_id";
    fetchBlob(sha, projectId, repositoryId, locationId);
  }

  public static void fetchBlob(
      String sha, String projectId, String repositoryId, String locationId) throws Exception {
    if (sha == null || sha.isEmpty()) {
      sha = "example-sha";
    }
    if (projectId == null || projectId.isEmpty()) {
      projectId = "example-project_id";
    }
    if (repositoryId == null || repositoryId.isEmpty()) {
      repositoryId = "example-repository_id";
    }
    if (locationId == null || locationId.isEmpty()) {
      locationId = "example-location_id";
    }

    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newHttpJsonBuilder().build();

    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String repository = RepositoryName.of(projectId, locationId, repositoryId).toString();

      FetchBlobRequest request =
          FetchBlobRequest.newBuilder()
              .setRepository(repository)
              .setSha(sha)
              .build();

      FetchBlobResponse response = client.fetchBlob(request);
      System.out.println("Fetched blob size: " + response.getContent().length() + " bytes");
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_fetch_blob]