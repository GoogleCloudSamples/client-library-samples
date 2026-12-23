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

// [START contactcenterinsights_v1_contactcenterinsights_issuemodel_update]
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.IssueModel;
import com.google.cloud.contactcenterinsights.v1.IssueModelName;
import com.google.protobuf.FieldMask;

public class UpdateIssueModel {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String issueModelId = "example-issue-model-id";
    updateIssueModel(projectId, locationId, issueModelId);
  }

  public static void updateIssueModel(String projectId, String locationId, String issueModelId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      IssueModel issueModel =
          IssueModel.newBuilder()
              .setName(IssueModelName.of(projectId, locationId, issueModelId).toString())
              .setDisplayName("Updated Issue Model")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      IssueModel response = client.updateIssueModel(issueModel, updateMask);
      System.out.printf("Updated issue model name: %s%n", response.getName());
      System.out.printf("Updated issue model display name: %s%n", response.getDisplayName());
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_issuemodel_update]