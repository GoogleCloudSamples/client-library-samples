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

// [START securesourcemanager_v1_securesourcemanager_pullrequestcomment_update]
import com.google.cloud.securesourcemanager.v1.PullRequestComment;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import com.google.protobuf.FieldMask;
import java.util.concurrent.TimeUnit;

public class UpdatePullRequestComment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String pullRequestId = "example-pull_request_id";
    String pullRequestCommentId = "example-pull_request_comment_id";
    updatePullRequestComment(
        projectId, locationId, repositoryId, pullRequestId, pullRequestCommentId);
  }

  public static void updatePullRequestComment(
      String projectId,
      String locationId,
      String repositoryId,
      String pullRequestId,
      String pullRequestCommentId)
      throws Exception {
    SecureSourceManagerSettings settings = SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String commentName =
          String.format(
              "projects/%s/locations/%s/repositories/%s/pullRequests/%s/pullRequestComments/%s",
              projectId, locationId, repositoryId, pullRequestId, pullRequestCommentId);

      PullRequestComment pullRequestComment =
          PullRequestComment.newBuilder()
              .setName(commentName)
              .setComment(
                  PullRequestComment.Comment.newBuilder()
                      .setBody("Updated comment text")
                      .build())
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("comment.body").build();

      PullRequestComment response =
          client.updatePullRequestCommentAsync(pullRequestComment, updateMask)
              .get(5, TimeUnit.MINUTES);

      System.out.println("Updated pull request comment: " + response.getName());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_pullrequestcomment_update]