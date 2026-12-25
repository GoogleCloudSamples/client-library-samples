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

// [START securesourcemanager_v1_securesourcemanager_issuecomment_update]
import com.google.cloud.securesourcemanager.v1.IssueComment;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import com.google.protobuf.FieldMask;
import java.util.concurrent.TimeUnit;

public class UpdateIssueComment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String issueId = "example-issue-id";
    String issueCommentId = "example-issue-comment-id";
    updateIssueComment(projectId, locationId, repositoryId, issueId, issueCommentId);
  }

  /**
   * Updates the body of an existing issue comment in a Secure Source Manager repository.
   */
  public static void updateIssueComment(
      String projectId,
      String locationId,
      String repositoryId,
      String issueId,
      String issueCommentId)
      throws Exception {
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String commentName =
          String.format(
              "projects/%s/locations/%s/repositories/%s/issues/%s/issueComments/%s",
              projectId, locationId, repositoryId, issueId, issueCommentId);

      IssueComment issueComment =
          IssueComment.newBuilder()
              .setName(commentName)
              .setBody("Updated comment text.")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("body").build();

      // UpdateIssueComment is a long-running operation; wait for the operation to complete.
      IssueComment response =
          client.updateIssueCommentAsync(issueComment, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Updated issue comment: " + response.getName());
      System.out.println("Body: " + response.getBody());
      if (response.hasCreateTime()) {
        System.out.println("Create time: " + response.getCreateTime().getSeconds());
      }
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_issuecomment_update]