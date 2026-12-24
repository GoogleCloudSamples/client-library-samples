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

// [START securesourcemanager_v1_securesourcemanager_pullrequestcomment_create]
import com.google.cloud.securesourcemanager.v1.PullRequestComment;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.util.concurrent.TimeUnit;

public class CreatePullRequestComment {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String pullRequestId = "example-pull_request_id";
    String projectId = "example-project_id";
    createPullRequestComment(locationId, repositoryId, pullRequestId, projectId);
  }

  public static void createPullRequestComment(
      String locationId, String repositoryId, String pullRequestId, String projectId)
      throws Exception {
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String parent =
          String.format(
              "projects/%s/locations/%s/repositories/%s/pullRequests/%s",
              projectId, locationId, repositoryId, pullRequestId);

      PullRequestComment pullRequestComment =
          PullRequestComment.newBuilder()
              .setComment(
                  PullRequestComment.Comment.newBuilder()
                      .setBody("Sample pull request comment.")
                      .build())
              .build();

      PullRequestComment response =
          client.createPullRequestCommentAsync(parent, pullRequestComment).get(5, TimeUnit.MINUTES);

      System.out.println("Created pull request comment: " + response.getName());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_pullrequestcomment_create]