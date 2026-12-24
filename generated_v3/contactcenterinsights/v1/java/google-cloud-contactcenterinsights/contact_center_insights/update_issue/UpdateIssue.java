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

// [START contactcenterinsights_v1_contactcenterinsights_issue_update]
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsSettings;
import com.google.cloud.contactcenterinsights.v1.Issue;
import com.google.cloud.contactcenterinsights.v1.IssueName;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateIssue {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String issueModelId = "example-issue-model-id";
    String issueId = "example-issue-id";
    updateIssue(projectId, locationId, issueModelId, issueId);
  }

  /** Updates the display name of an existing Contact Center Insights issue. */
  public static void updateIssue(
      String projectId, String locationId, String issueModelId, String issueId)
      throws IOException {
    // Configure regional endpoint required for Contact Center Insights.
    ContactCenterInsightsSettings.Builder settingsBuilder =
        ContactCenterInsightsSettings.newBuilder();
    if (!"global".equals(locationId)) {
      settingsBuilder.setEndpoint(
          String.format("%s-contactcenterinsights.googleapis.com:443", locationId));
    }
    ContactCenterInsightsSettings settings = settingsBuilder.build();

    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create(settings)) {
      Issue issue =
          Issue.newBuilder()
              .setName(IssueName.of(projectId, locationId, issueModelId, issueId).toString())
              .setDisplayName("Updated Issue Name")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      try {
        Issue response = client.updateIssue(issue, updateMask);
        System.out.println("Updated issue display name: " + response.getDisplayName());
        System.out.println("Updated issue name: " + response.getName());
      } catch (NotFoundException e) {
        System.err.println(
            String.format(
                "error: issue not found for project=%s location=%s issueModel=%s issue=%s: %s",
                projectId, locationId, issueModelId, issueId, e.getMessage()));
        throw e;
      }
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_issue_update]