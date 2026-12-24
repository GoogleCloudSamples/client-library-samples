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

// [START securesourcemanager_v1_securesourcemanager_merge_pull_request]
import com.google.cloud.securesourcemanager.v1.MergePullRequestRequest;
import com.google.cloud.securesourcemanager.v1.PullRequest;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.util.concurrent.TimeUnit;

public class MergePullRequest {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String pullRequestId = "example-pull_request_id";
    String projectId = "example-project_id";
    mergePullRequest(locationId, repositoryId, pullRequestId, projectId);
  }

  /** Merges an open pull request in a Secure Source Manager repository. */
  public static void mergePullRequest(
      String locationId, String repositoryId, String pullRequestId, String projectId)
      throws Exception {
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/repositories/%s/pullRequests/%s",
              projectId, locationId, repositoryId, pullRequestId);

      MergePullRequestRequest request =
          MergePullRequestRequest.newBuilder().setName(name).build();

      PullRequest response = client.mergePullRequestAsync(request).get(5, TimeUnit.MINUTES);
      System.out.println("Pull Request Name: " + response.getName());
      if (response.hasCreateTime()) {
        System.out.println("Create Time: " + response.getCreateTime().getSeconds());
      }
      System.out.println("State: " + response.getState());
      System.out.println("Title: " + response.getTitle());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_merge_pull_request]