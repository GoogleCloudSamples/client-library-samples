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

// [START contactcenterinsights_v1_contactcenterinsights_bulk_upload_feedback_labels]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.contactcenterinsights.v1.BulkUploadFeedbackLabelsMetadata;
import com.google.cloud.contactcenterinsights.v1.BulkUploadFeedbackLabelsRequest;
import com.google.cloud.contactcenterinsights.v1.BulkUploadFeedbackLabelsResponse;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.LocationName;
import com.google.longrunning.Operation;

public class BulkUploadFeedbackLabels {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String gcsObjectUri = "gs://example-bucket/feedback_labels.csv";
    bulkUploadFeedbackLabels(projectId, locationId, gcsObjectUri);
  }

  /**
   * Bulk uploads feedback labels from a Cloud Storage CSV file to Contact Center Insights.
   */
  public static void bulkUploadFeedbackLabels(
      String projectId, String locationId, String gcsObjectUri) throws Exception {
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      BulkUploadFeedbackLabelsRequest.GcsSource gcsSource =
          BulkUploadFeedbackLabelsRequest.GcsSource.newBuilder()
              .setFormat(BulkUploadFeedbackLabelsRequest.GcsSource.Format.CSV)
              .setObjectUri(gcsObjectUri)
              .build();

      BulkUploadFeedbackLabelsRequest request =
          BulkUploadFeedbackLabelsRequest.newBuilder()
              .setParent(parent)
              .setGcsSource(gcsSource)
              .build();

      // BulkUploadFeedbackLabels is a long-running operation; poll until completion.
      OperationFuture<BulkUploadFeedbackLabelsResponse, BulkUploadFeedbackLabelsMetadata>
          operationFuture = client.bulkUploadFeedbackLabelsAsync(request);
      String operationName = operationFuture.getName();
      Operation operation = client.getOperationsClient().getOperation(operationName);
      while (!operation.getDone()) {
        Thread.sleep(2000L);
        operation = client.getOperationsClient().getOperation(operationName);
      }
      if (operation.hasError()) {
        throw new IllegalStateException(
            "Bulk upload feedback labels failed: " + operation.getError().getMessage());
      }
      System.out.println("Operation Name: " + operation.getName());
      if (operation.hasMetadata()) {
        BulkUploadFeedbackLabelsMetadata metadata =
            operation.getMetadata().unpack(BulkUploadFeedbackLabelsMetadata.class);
        System.out.println(
            "Processed Object Count: " + metadata.getUploadStats().getProcessedObjectCount());
        System.out.println(
            "Successful Upload Count: " + metadata.getUploadStats().getSuccessfulUploadCount());
      }
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_bulk_upload_feedback_labels]