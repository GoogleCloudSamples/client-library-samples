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

// [START contactcenterinsights_v1_contactcenterinsights_export_issue_model]
import com.google.api.gax.longrunning.OperationSnapshot;
import com.google.api.gax.rpc.StatusCode;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsSettings;
import com.google.cloud.contactcenterinsights.v1.ExportIssueModelRequest;
import com.google.cloud.contactcenterinsights.v1.IssueModelName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class ExportIssueModel {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String issueModelId = "example-issue-model-id";
    String gcsDestinationObjectUri = "gs://example-bucket/example-object";
    exportIssueModel(projectId, locationId, issueModelId, gcsDestinationObjectUri);
  }

  /** Exports an issue model to a Cloud Storage object URI. */
  public static void exportIssueModel(
      String projectId, String locationId, String issueModelId, String gcsDestinationObjectUri)
      throws IOException, ExecutionException, InterruptedException {
    ContactCenterInsightsSettings.Builder settingsBuilder =
        ContactCenterInsightsSettings.newBuilder();
    if (locationId != null && !locationId.isEmpty() && !"global".equalsIgnoreCase(locationId)) {
      settingsBuilder.setEndpoint(
          String.format("%s-contactcenterinsights.googleapis.com:443", locationId));
    }
    ContactCenterInsightsSettings settings = settingsBuilder.build();

    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create(settings)) {
      String name = IssueModelName.of(projectId, locationId, issueModelId).toString();

      ExportIssueModelRequest.GcsDestination gcsDestination =
          ExportIssueModelRequest.GcsDestination.newBuilder()
              .setObjectUri(gcsDestinationObjectUri)
              .build();

      ExportIssueModelRequest request =
          ExportIssueModelRequest.newBuilder()
              .setName(name)
              .setGcsDestination(gcsDestination)
              .build();

      try {
        // ExportIssueModel is a long-running operation; wait for it to complete.
        OperationSnapshot operation =
            client.exportIssueModelAsync(request).getPollingFuture().get();
        if (operation.getErrorCode() != null
            && operation.getErrorCode().getCode() != StatusCode.Code.OK) {
          throw new IOException(
              String.format(
                  "Operation %s failed (%s): %s",
                  operation.getName(), operation.getErrorCode(), operation.getErrorMessage()));
        }
        System.out.printf("Exported issue model: %s%n", name);
        System.out.printf("Destination URI: %s%n", gcsDestinationObjectUri);
      } catch (ExecutionException | InterruptedException | IOException e) {
        System.err.printf(
            "error: failed to export issue model %s in project %s location %s: %s%n",
            issueModelId, projectId, locationId, e.getMessage());
        throw e;
      }
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_export_issue_model]