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

// [START securesourcemanager_v1_securesourcemanager_issue_update]
import com.google.cloud.securesourcemanager.v1.Issue;
import com.google.cloud.securesourcemanager.v1.IssueName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateIssue {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String issueId = "example-issue_id";
    updateIssue(projectId, locationId, repositoryId, issueId);
  }

  public static void updateIssue(
      String projectId, String locationId, String repositoryId, String issueId) throws Exception {
    SecureSourceManagerSettings settings = SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      Issue issue =
          Issue.newBuilder()
              .setName(IssueName.of(projectId, locationId, repositoryId, issueId).toString())
              .setBody("Updated description for the issue.")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("body").build();

      Issue updatedIssue = client.updateIssueAsync(issue, updateMask).get(3, TimeUnit.MINUTES);
      System.out.println("Updated issue: " + updatedIssue.getName());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_issue_update]