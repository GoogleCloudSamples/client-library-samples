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

// [START securesourcemanager_v1_securesourcemanager_open_pull_request]
import com.google.cloud.securesourcemanager.v1.OpenPullRequestRequest;
import com.google.cloud.securesourcemanager.v1.PullRequest;
import com.google.cloud.securesourcemanager.v1.PullRequestName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

public class OpenPullRequest {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String pullRequestId = "example-pull_request_id";
    String projectId = "example-project_id";
    openPullRequest(locationId, repositoryId, pullRequestId, projectId);
  }

  /** Opens a closed pull request in a Secure Source Manager repository. */
  public static void openPullRequest(
      String locationId, String repositoryId, String pullRequestId, String projectId)
      throws Exception {
    SecureSourceManagerSettings settings = SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String name =
          PullRequestName.of(projectId, locationId, repositoryId, pullRequestId).toString();

      OpenPullRequestRequest request = OpenPullRequestRequest.newBuilder().setName(name).build();

      // OpenPullRequest is a long-running operation.
      PullRequest response = client.openPullRequestAsync(request).get(5, TimeUnit.MINUTES);
      System.out.println("Opened pull request: " + response.getName());
      if (response.hasCreateTime()) {
        System.out.println(
            "Creation Date: "
                + Instant.ofEpochSecond(
                    response.getCreateTime().getSeconds(), response.getCreateTime().getNanos()));
      }
      System.out.println("State: " + response.getState());
      System.out.println("Title: " + response.getTitle());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_open_pull_request]