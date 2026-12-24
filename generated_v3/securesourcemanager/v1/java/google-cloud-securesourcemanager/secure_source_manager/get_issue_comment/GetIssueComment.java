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

// [START securesourcemanager_v1_securesourcemanager_issuecomment_get]
import com.google.cloud.securesourcemanager.v1.GetIssueCommentRequest;
import com.google.cloud.securesourcemanager.v1.IssueComment;
import com.google.cloud.securesourcemanager.v1.IssueCommentName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;

public class GetIssueComment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String issueId = "example-issue-id";
    String issueCommentId = "example-issue-comment-id";
    getIssueComment(projectId, locationId, repositoryId, issueId, issueCommentId);
  }

  /** Retrieves an issue comment from a Secure Source Manager repository. */
  public static void getIssueComment(
      String projectId,
      String locationId,
      String repositoryId,
      String issueId,
      String issueCommentId)
      throws Exception {
    SecureSourceManagerSettings settings = SecureSourceManagerSettings.newHttpJsonBuilder().build();

    // Initialize client that will be automatically closed using try-with-resources.
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String name =
          IssueCommentName.of(projectId, locationId, repositoryId, issueId, issueCommentId)
              .toString();

      GetIssueCommentRequest request = GetIssueCommentRequest.newBuilder().setName(name).build();

      IssueComment response = client.getIssueComment(request);
      System.out.println("Retrieved issue comment: " + response.getName());
      System.out.println("Body: " + response.getBody());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_issuecomment_get]