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

package com.google.cloud.contactcenterinsights.v1;

// [START contactcenterinsights_v1_contactcenterinsights_issue_delete]
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.IssueName;

public class DeleteIssue {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String issueModelId = "example-issue_model_id";
    String issueId = "example-issue_id";
    deleteIssue(projectId, locationId, issueModelId, issueId);
  }

  public static void deleteIssue(
      String projectId, String locationId, String issueModelId, String issueId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      // Construct the issue resource identifier.
      String name = IssueName.of(projectId, locationId, issueModelId, issueId).toString();

      client.deleteIssue(name);
      System.out.println("Deleted issue: " + name);
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_issue_delete]