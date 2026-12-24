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

// [START securesourcemanager_v1_securesourcemanager_pullrequest_create]
import com.google.cloud.securesourcemanager.v1.PullRequest;
import com.google.cloud.securesourcemanager.v1.RepositoryName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreatePullRequest {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String projectId = "example-project_id";
    createPullRequest(locationId, repositoryId, projectId);
  }

  public static void createPullRequest(String locationId, String repositoryId, String projectId)
      throws Exception {
    SecureSourceManagerSettings settings = SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      // Format the parent repository resource path.
      String parent = RepositoryName.of(projectId, locationId, repositoryId).toString();

      // Configure the pull request with target branch, source branch, and metadata.
      PullRequest pullRequest =
          PullRequest.newBuilder()
              .setTitle("Example pull request title")
              .setBody("Detailed notes about the changes in this pull request.")
              .setBase(PullRequest.Branch.newBuilder().setRef("main").build())
              .setHead(PullRequest.Branch.newBuilder().setRef("feature-branch").build())
              .build();

      // Initiate the create pull request operation and wait for completion.
      PullRequest response =
          client.createPullRequestAsync(parent, pullRequest).get(5, TimeUnit.MINUTES);

      System.out.println("Created pull request: " + response.getName());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_pullrequest_create]