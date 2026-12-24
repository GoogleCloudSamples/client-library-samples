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

// [START securesourcemanager_v1_securesourcemanager_issue_delete]
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.util.concurrent.TimeUnit;

public class DeleteIssue {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String issueId = "example-issue_id";
    String projectId = "example-project_id";
    deleteIssue(locationId, repositoryId, issueId, projectId);
  }

  /** Deletes an issue in a Secure Source Manager repository. */
  public static void deleteIssue(
      String locationId, String repositoryId, String issueId, String projectId)
      throws Exception {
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

      client.deleteIssueAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted issue: " + name);
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_issue_delete]