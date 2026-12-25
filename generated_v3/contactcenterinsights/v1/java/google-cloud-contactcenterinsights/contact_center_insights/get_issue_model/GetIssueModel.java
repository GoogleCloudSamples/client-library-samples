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

// [START contactcenterinsights_v1_contactcenterinsights_issuemodel_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.IssueModel;
import com.google.cloud.contactcenterinsights.v1.IssueModelName;

public class GetIssueModel {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String issueModelId = "example-issue-model-id";
    getIssueModel(projectId, locationId, issueModelId);
  }

  public static void getIssueModel(String projectId, String locationId, String issueModelId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      // Construct the resource name for the issue model
      String name = IssueModelName.of(projectId, locationId, issueModelId).toString();

      IssueModel response = client.getIssueModel(name);

      System.out.println("Issue Model name: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      System.out.println("State: " + response.getState());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the issue model exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetIssueModel failed for issue model %s in location %s and project %s: %s",
              issueModelId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_issuemodel_get]