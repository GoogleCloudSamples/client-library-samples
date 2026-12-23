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

// [START contactcenterinsights_v1_contactcenterinsights_issue_get]
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsSettings;
import com.google.cloud.contactcenterinsights.v1.Issue;
import com.google.cloud.contactcenterinsights.v1.IssueName;
import java.io.IOException;

public class GetIssue {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String issueModelId = "example-issue-model-id";
    String issueId = "example-issue-id";
    getIssue(projectId, locationId, issueModelId, issueId);
  }

  /** Retrieves an issue from a Contact Center Insights issue model. */
  public static void getIssue(
      String projectId, String locationId, String issueModelId, String issueId)
      throws IOException {
    // Configure the regional endpoint for Contact Center Insights.
    ContactCenterInsightsSettings settings =
        ContactCenterInsightsSettings.newBuilder()
            .setEndpoint(String.format("%s-contactcenterinsights.googleapis.com:443", locationId))
            .build();

    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create(settings)) {
      String name = IssueName.of(projectId, locationId, issueModelId, issueId).toString();

      try {
        Issue response = client.getIssue(name);
        System.out.println("Issue name: " + response.getName());
        System.out.println("Display name: " + response.getDisplayName());
      } catch (NotFoundException e) {
        System.err.println(
            String.format(
                "error: Issue not found (project_id=%s, location=%s, issue_model_id=%s,"
                    + " issue_id=%s): %s",
                projectId, locationId, issueModelId, issueId, e.getMessage()));
        throw e;
      }
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_issue_get]