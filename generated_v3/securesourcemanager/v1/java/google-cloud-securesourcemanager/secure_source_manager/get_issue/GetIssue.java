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

// [START securesourcemanager_v1_securesourcemanager_issue_get]
import com.google.cloud.securesourcemanager.v1.GetIssueRequest;
import com.google.cloud.securesourcemanager.v1.Issue;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.io.IOException;

public class GetIssue {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String issueId = "example-issue_id";
    getIssue(projectId, locationId, repositoryId, issueId);
  }

  public static void getIssue(
      String projectId, String locationId, String repositoryId, String issueId)
      throws IOException {
    // Initialize client with Application Default Credentials and regional REP endpoint
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newBuilder()
            .setEndpoint(
                String.format("securesourcemanager.%s.rep.googleapis.com:443", locationId))
            .build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/repositories/%s/issues/%s",
              projectId, locationId, repositoryId, issueId);

      GetIssueRequest request = GetIssueRequest.newBuilder().setName(name).build();

      Issue response = client.getIssue(request);
      System.out.println("Issue name: " + response.getName());
      System.out.println("Issue title: " + response.getTitle());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_issue_get]