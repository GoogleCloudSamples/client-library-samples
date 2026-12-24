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

// [START securesourcemanager_v1_securesourcemanager_pullrequestcomment_delete]
import com.google.cloud.securesourcemanager.v1.PullRequestCommentName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeletePullRequestComment {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String pullRequestId = "example-pull_request_id";
    String commentId = "example-comment_id";
    String projectId = "example-project_id";
    deletePullRequestComment(locationId, repositoryId, pullRequestId, commentId, projectId);
  }

  /** Deletes a pull request comment in Secure Source Manager. */
  public static void deletePullRequestComment(
      String locationId,
      String repositoryId,
      String pullRequestId,
      String commentId,
      String projectId)
      throws Exception {
    SecureSourceManagerSettings settings = SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String name =
          PullRequestCommentName.of(projectId, locationId, repositoryId, pullRequestId, commentId)
              .toString();

      // DeletePullRequestComment is a long-running operation; wait for it to complete.
      client.deletePullRequestCommentAsync(name).get();
      System.out.println("Deleted pull request comment: " + name);
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_pullrequestcomment_delete]