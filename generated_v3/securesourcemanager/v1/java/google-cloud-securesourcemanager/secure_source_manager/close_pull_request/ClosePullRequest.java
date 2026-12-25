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

// [START securesourcemanager_v1_securesourcemanager_close_pull_request]
import com.google.cloud.securesourcemanager.v1.ClosePullRequestRequest;
import com.google.cloud.securesourcemanager.v1.PullRequest;
import com.google.cloud.securesourcemanager.v1.PullRequestName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.time.Instant;

public class ClosePullRequest {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String pullRequestId = "example-pull_request_id";
    String projectId = "example-project_id";
    closePullRequest(locationId, repositoryId, pullRequestId, projectId);
  }

  /** Closes an open pull request in a Secure Source Manager repository. */
  public static void closePullRequest(
      String locationId, String repositoryId, String pullRequestId, String projectId)
      throws Exception {
    SecureSourceManagerSettings settings = SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String name =
          PullRequestName.of(projectId, locationId, repositoryId, pullRequestId).toString();

      ClosePullRequestRequest request =
          ClosePullRequestRequest.newBuilder()
              .setName(name)
              .build();

      // Wait for the long-running operation to complete.
      PullRequest response = client.closePullRequestAsync(request).get();
      String createTime =
          response.hasCreateTime()
              ? Instant.ofEpochSecond(
                      response.getCreateTime().getSeconds(), response.getCreateTime().getNanos())
                  .toString()
              : "N/A";
      System.out.println("Resource name: " + response.getName());
      System.out.println("Title: " + response.getTitle());
      System.out.println("Creation date: " + createTime);
      System.out.println("Base branch: " + response.getBase().getRef());
      System.out.println("Head branch: " + response.getHead().getRef());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_close_pull_request]