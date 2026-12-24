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

// [START securesourcemanager_v1_securesourcemanager_pullrequest_get]
import com.google.cloud.securesourcemanager.v1.GetPullRequestRequest;
import com.google.cloud.securesourcemanager.v1.PullRequest;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;

public class GetPullRequest {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String pullRequestId = "example-pull-request-id";
    getPullRequest(projectId, locationId, repositoryId, pullRequestId);
  }

  /** Gets details of a pull request in a Secure Source Manager repository. */
  public static void getPullRequest(
      String projectId, String locationId, String repositoryId, String pullRequestId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newBuilder()
            .setEndpoint(
                String.format("securesourcemanager.%s.rep.googleapis.com:443", locationId))
            .build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/repositories/%s/pullRequests/%s",
              projectId, locationId, repositoryId, pullRequestId);

      GetPullRequestRequest request = GetPullRequestRequest.newBuilder().setName(name).build();

      PullRequest response = client.getPullRequest(request);
      System.out.println("Pull Request name: " + response.getName());
      System.out.println("State: " + response.getState());
      System.out.println("Title: " + response.getTitle());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_pullrequest_get]