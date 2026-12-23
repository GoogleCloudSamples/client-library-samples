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

// [START securesourcemanager_v1_securesourcemanager_issues_list]
import com.google.cloud.securesourcemanager.v1.Issue;
import com.google.cloud.securesourcemanager.v1.ListIssuesRequest;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;

public class ListIssues {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String projectId = "example-project_id";
    listIssues(locationId, repositoryId, projectId);
  }

  /**
   * Lists issues in a Secure Source Manager repository.
   *
   * @param locationId the Google Cloud region where the repository is hosted
   * @param repositoryId the ID of the Secure Source Manager repository
   * @param projectId the Google Cloud project ID
   */
  public static void listIssues(String locationId, String repositoryId, String projectId)
      throws Exception {
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newBuilder()
            .setEndpoint(String.format("securesourcemanager.%s.rep.googleapis.com:443", locationId))
            .build();
    // Initialize client that will be closed when the block exits
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String parent =
          String.format(
              "projects/%s/locations/%s/repositories/%s", projectId, locationId, repositoryId);

      ListIssuesRequest request = ListIssuesRequest.newBuilder().setParent(parent).build();

      for (Issue issue : client.listIssues(request).iterateAll()) {
        System.out.println("Issue: " + issue.getName());
        if (issue.hasCreateTime()) {
          System.out.println("  Create Time: " + issue.getCreateTime().getSeconds());
        }
        System.out.println("  State: " + issue.getState());
        System.out.println("  Title: " + issue.getTitle());
      }
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_issues_list]