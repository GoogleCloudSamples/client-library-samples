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

// [START contactcenterinsights_v1_contactcenterinsights_calculate_issue_model_stats]
import com.google.cloud.contactcenterinsights.v1.CalculateIssueModelStatsRequest;
import com.google.cloud.contactcenterinsights.v1.CalculateIssueModelStatsResponse;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.IssueModelName;

public class CalculateIssueModelStats {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String issueModelId = "example-issue-model-id";
    calculateIssueModelStats(projectId, locationId, issueModelId);
  }

  /** Calculates label statistics for an existing issue model. */
  public static void calculateIssueModelStats(
      String projectId, String locationId, String issueModelId) throws Exception {
    // Initialize client that will be closed when the try-with-resources block exits.
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      String issueModel = IssueModelName.of(projectId, locationId, issueModelId).toString();
      CalculateIssueModelStatsRequest request =
          CalculateIssueModelStatsRequest.newBuilder().setIssueModel(issueModel).build();

      CalculateIssueModelStatsResponse response = client.calculateIssueModelStats(request);

      System.out.printf(
          "Analyzed conversations count: %d%n",
          response.getCurrentStats().getAnalyzedConversationsCount());
      System.out.printf(
          "Unclassified conversations count: %d%n",
          response.getCurrentStats().getUnclassifiedConversationsCount());
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_calculate_issue_model_stats]