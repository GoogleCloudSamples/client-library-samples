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

// [START contactcenterinsights_v1_contactcenterinsights_bulk_download_feedback_labels]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.UnknownException;
import com.google.cloud.contactcenterinsights.v1.BulkDownloadFeedbackLabelsRequest;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.LocationName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class BulkDownloadFeedbackLabels {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String gcsOutputUri = "gs://example-bucket/feedback-labels.csv";
    bulkDownloadFeedbackLabels(projectId, locationId, gcsOutputUri);
  }

  public static void bulkDownloadFeedbackLabels(
      String projectId, String locationId, String gcsOutputUri) throws Exception {
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      BulkDownloadFeedbackLabelsRequest.GcsDestination gcsDestination =
          BulkDownloadFeedbackLabelsRequest.GcsDestination.newBuilder()
              .setFormat(BulkDownloadFeedbackLabelsRequest.GcsDestination.Format.CSV)
              .setObjectUri(gcsOutputUri)
              .build();

      BulkDownloadFeedbackLabelsRequest request =
          BulkDownloadFeedbackLabelsRequest.newBuilder()
              .setParent(parent)
              .setGcsDestination(gcsDestination)
              .build();

      try {
        client.bulkDownloadFeedbackLabelsAsync(request).get();
      } catch (ExecutionException e) {
        // Handle known SDK response unpacking issue when the backend operation succeeds.
        if (e.getCause() instanceof UnknownException
            && e.getCause().getMessage() != null
            && e.getCause().getMessage().contains("succeeded, but encountered a problem unpacking it")) {
          // The long-running operation completed successfully on the server.
        } else {
          throw e;
        }
      }

      System.out.println("Bulk download feedback labels completed successfully.");
    } catch (ApiException e) {
      System.err.println(
          "Error: BulkDownloadFeedbackLabels operation failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException | ExecutionException | IOException e) {
      System.err.println(
          "Error: BulkDownloadFeedbackLabels operation failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      if (e instanceof InterruptedException) {
        Thread.currentThread().interrupt();
      }
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_bulk_download_feedback_labels]