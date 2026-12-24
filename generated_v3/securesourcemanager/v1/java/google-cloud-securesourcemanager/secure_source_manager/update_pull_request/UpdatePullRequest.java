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

// [START securesourcemanager_v1_securesourcemanager_pullrequest_update]
import com.google.cloud.securesourcemanager.v1.PullRequest;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import com.google.protobuf.FieldMask;
import java.util.concurrent.TimeUnit;

public class UpdatePullRequest {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String pullRequestId = "example-pull_request_id";
    updatePullRequest(projectId, locationId, repositoryId, pullRequestId);
  }

  /**
   * Updates the body of a Secure Source Manager pull request.
   *
   * @param projectId Google Cloud project ID.
   * @param locationId Google Cloud region of the repository.
   * @param repositoryId Secure Source Manager repository ID.
   * @param pullRequestId Pull request ID.
   */
  public static void updatePullRequest(
      String projectId, String locationId, String repositoryId, String pullRequestId)
      throws Exception {
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newBuilder()
            .setEndpoint(
                String.format("securesourcemanager.%s.rep.googleapis.com:443", locationId))
            .build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      PullRequest pullRequest =
          PullRequest.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/repositories/%s/pullRequests/%s",
                      projectId, locationId, repositoryId, pullRequestId))
              .setBody("Updated description for the pull request.")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("body").build();

      PullRequest response =
          client.updatePullRequestAsync(pullRequest, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Updated pull request: " + response.getName());
      System.out.println("Body: " + response.getBody());
      System.out.println("State: " + response.getState());
      System.out.println("Title: " + response.getTitle());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_pullrequest_update]