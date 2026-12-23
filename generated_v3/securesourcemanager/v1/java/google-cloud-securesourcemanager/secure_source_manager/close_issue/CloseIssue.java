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

// [START securesourcemanager_v1_securesourcemanager_close_issue]
import com.google.cloud.securesourcemanager.v1.CloseIssueRequest;
import com.google.cloud.securesourcemanager.v1.Issue;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CloseIssue {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String issueId = "example-issue_id";
    String projectId = "example-project_id";
    closeIssue(locationId, repositoryId, issueId, projectId);
  }

  public static void closeIssue(
      String locationId, String repositoryId, String issueId, String projectId) throws Exception {
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/repositories/%s/issues/%s",
              projectId, locationId, repositoryId, issueId);

      CloseIssueRequest request = CloseIssueRequest.newBuilder().setName(name).build();

      // CloseIssue is a long-running operation; wait for resolution
      Issue response = client.closeIssueAsync(request).get(5, TimeUnit.MINUTES);

      System.out.println("Closed issue: " + response.getName());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_close_issue]