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

// [START contactcenterinsights_v1_contactcenterinsights_undeploy_issue_model]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.longrunning.OperationSnapshot;
import com.google.api.gax.rpc.StatusCode;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.IssueModelName;
import com.google.cloud.contactcenterinsights.v1.UndeployIssueModelMetadata;
import com.google.cloud.contactcenterinsights.v1.UndeployIssueModelRequest;
import com.google.cloud.contactcenterinsights.v1.UndeployIssueModelResponse;

public class UndeployIssueModel {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String issueModelId = "example-issue_model_id";
    undeployIssueModel(projectId, locationId, issueModelId);
  }

  /** Undeploys an issue model in Contact Center Insights. */
  public static void undeployIssueModel(String projectId, String locationId, String issueModelId)
      throws Exception {
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      String name = IssueModelName.of(projectId, locationId, issueModelId).toString();

      UndeployIssueModelRequest request =
          UndeployIssueModelRequest.newBuilder().setName(name).build();

      // UndeployIssueModel is a long-running operation; wait for completion.
      OperationFuture<UndeployIssueModelResponse, UndeployIssueModelMetadata> operation =
          client.undeployIssueModelAsync(request);
      OperationSnapshot snapshot = operation.getPollingFuture().get();
      if (snapshot.getErrorCode() != null
          && snapshot.getErrorCode().getCode() != StatusCode.Code.OK) {
        throw new IllegalStateException(
            "UndeployIssueModel failed ("
                + snapshot.getErrorCode().getCode()
                + "): "
                + snapshot.getErrorMessage());
      }
      System.out.println("Undeployed issue model: " + name);
      System.out.println("Operation: " + snapshot.getName());
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_undeploy_issue_model]