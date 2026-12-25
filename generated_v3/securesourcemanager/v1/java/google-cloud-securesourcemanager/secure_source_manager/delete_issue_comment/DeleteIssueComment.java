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

// [START securesourcemanager_v1_securesourcemanager_issuecomment_delete]
import com.google.cloud.securesourcemanager.v1.IssueCommentName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;

public class DeleteIssueComment {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String issueId = "example-issue_id";
    String commentId = "example-comment_id";
    String projectId = "example-project_id";
    deleteIssueComment(locationId, repositoryId, issueId, commentId, projectId);
  }

  /** Deletes an issue comment from a Secure Source Manager repository issue. */
  public static void deleteIssueComment(
      String locationId,
      String repositoryId,
      String issueId,
      String commentId,
      String projectId)
      throws Exception {
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String name =
          IssueCommentName.of(projectId, locationId, repositoryId, issueId, commentId).toString();

      // Wait for the long-running operation to complete.
      client.deleteIssueCommentAsync(name).get();
      System.out.println("Deleted issue comment: " + name);
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_issuecomment_delete]