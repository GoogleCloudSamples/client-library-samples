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

// [START contactcenterinsights_v1_contactcenterinsights_issuemodel_create]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsSettings;
import com.google.cloud.contactcenterinsights.v1.IssueModel;
import com.google.cloud.contactcenterinsights.v1.LocationName;
import java.time.Duration;
import java.util.concurrent.ExecutionException;

public class CreateIssueModel {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    createIssueModel(projectId, locationId);
  }

  public static void createIssueModel(String projectId, String locationId) throws Exception {
    ContactCenterInsightsSettings.Builder settingsBuilder =
        ContactCenterInsightsSettings.newBuilder();
    settingsBuilder
        .createIssueModelOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                    .setTotalTimeoutDuration(Duration.ofMinutes(20))
                    .build()));

    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ContactCenterInsightsClient client =
        ContactCenterInsightsClient.create(settingsBuilder.build())) {
      String parent = LocationName.of(projectId, locationId).toString();
      IssueModel issueModel =
          IssueModel.newBuilder()
              .setDisplayName("example-issue-model")
              .setModelType(IssueModel.ModelType.TYPE_V2)
              .build();

      try {
        // CreateIssueModel is a long-running operation; wait for it to complete.
        IssueModel response = client.createIssueModelAsync(parent, issueModel).get();
        System.out.println("Created issue model: " + response.getName());
      } catch (ExecutionException e) {
        System.err.println(
            "error: failed to create issue model (project_id="
                + projectId
                + ", location="
                + locationId
                + "): "
                + e.getMessage());
        throw e;
      }
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_issuemodel_create]