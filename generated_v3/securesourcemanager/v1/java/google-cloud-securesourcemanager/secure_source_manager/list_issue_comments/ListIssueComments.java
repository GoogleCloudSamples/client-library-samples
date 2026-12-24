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

// [START securesourcemanager_v1_securesourcemanager_issuecomments_list]
import com.google.cloud.securesourcemanager.v1.IssueComment;
import com.google.cloud.securesourcemanager.v1.ListIssueCommentsRequest;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;

public class ListIssueComments {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String issueId = "example-issue_id";
    String projectId = "example-project_id";
    listIssueComments(locationId, repositoryId, issueId, projectId);
  }

  public static void listIssueComments(
      String locationId, String repositoryId, String issueId, String projectId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String parent =
          String.format(
              "projects/%s/locations/%s/repositories/%s/issues/%s",
              projectId, locationId, repositoryId, issueId);

      ListIssueCommentsRequest request =
          ListIssueCommentsRequest.newBuilder()
              .setParent(parent)
              .build();

      for (IssueComment issueComment : client.listIssueComments(request).iterateAll()) {
        System.out.println("Issue comment: " + issueComment.getName());
      }
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_issuecomments_list]