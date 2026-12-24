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

// [START securesourcemanager_v1_securesourcemanager_pullrequestcomment_get]
import com.google.cloud.securesourcemanager.v1.PullRequestComment;
import com.google.cloud.securesourcemanager.v1.PullRequestCommentName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.io.IOException;

public class GetPullRequestComment {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String pullRequestId = "example-pull_request_id";
    String pullRequestCommentId = "example-pull_request_comment_id";
    String projectId = "example-project_id";
    getPullRequestComment(locationId, repositoryId, pullRequestId, pullRequestCommentId, projectId);
  }

  /** Retrieves a pull request comment from a Secure Source Manager repository. */
  public static void getPullRequestComment(
      String locationId,
      String repositoryId,
      String pullRequestId,
      String pullRequestCommentId,
      String projectId)
      throws IOException {
    // Initialize client with HTTP/JSON transport; it closes when the block finishes.
    SecureSourceManagerSettings settings = SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String name =
          PullRequestCommentName.of(
                  projectId, locationId, repositoryId, pullRequestId, pullRequestCommentId)
              .toString();

      PullRequestComment comment = client.getPullRequestComment(name);
      System.out.println("Name: " + comment.getName());
      if (comment.hasCreateTime()) {
        System.out.println("Create Time: " + comment.getCreateTime().getSeconds());
      }
      if (comment.hasComment()) {
        System.out.println("Comment Body: " + comment.getComment().getBody());
      }
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_pullrequestcomment_get]