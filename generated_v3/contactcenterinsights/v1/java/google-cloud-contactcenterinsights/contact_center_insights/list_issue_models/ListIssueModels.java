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

// [START contactcenterinsights_v1_contactcenterinsights_issuemodels_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.IssueModel;
import com.google.cloud.contactcenterinsights.v1.ListIssueModelsResponse;

public class ListIssueModels {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listIssueModels(projectId, locationId);
  }

  public static void listIssueModels(String projectId, String locationId) throws Exception {
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      // Construct the parent resource path from the project and location identifiers.
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      ListIssueModelsResponse response = client.listIssueModels(parent);
      for (IssueModel issueModel : response.getIssueModelsList()) {
        System.out.println("Issue Model: " + issueModel.getName());
        System.out.println("Display Name: " + issueModel.getDisplayName());
        System.out.println("State: " + issueModel.getState());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListIssueModels request failed for location %s in project %s: %s",
              locationId, projectId, e.getMessage()));
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_issuemodels_list]