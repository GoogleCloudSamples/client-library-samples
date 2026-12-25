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

package com.google.cloud.documentai.v1beta3;

// [START documentai_v1beta3_documentservice_documents_batchdelete]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.documentai.v1beta3.BatchDatasetDocuments;
import com.google.cloud.documentai.v1beta3.BatchDeleteDocumentsMetadata;
import com.google.cloud.documentai.v1beta3.BatchDeleteDocumentsRequest;
import com.google.cloud.documentai.v1beta3.BatchDeleteDocumentsResponse;
import com.google.cloud.documentai.v1beta3.DocumentServiceClient;
import com.google.cloud.documentai.v1beta3.DocumentServiceSettings;
import com.google.longrunning.Operation;

public class BatchDeleteDocuments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String processorId = "example-processor-id";
    batchDeleteDocuments(projectId, locationId, processorId);
  }

  public static void batchDeleteDocuments(String projectId, String locationId, String processorId)
      throws Exception {
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentServiceSettings settings =
        DocumentServiceSettings.newBuilder().setEndpoint(endpoint).build();

    try (DocumentServiceClient client = DocumentServiceClient.create(settings)) {
      String dataset =
          String.format(
              "projects/%s/locations/%s/processors/%s/dataset",
              projectId, locationId, processorId);
      BatchDatasetDocuments datasetDocuments =
          BatchDatasetDocuments.newBuilder().setFilter("DisplayName=\"example.pdf\"").build();

      BatchDeleteDocumentsRequest request =
          BatchDeleteDocumentsRequest.newBuilder()
              .setDataset(dataset)
              .setDatasetDocuments(datasetDocuments)
              .build();

      OperationFuture<BatchDeleteDocumentsResponse, BatchDeleteDocumentsMetadata> future =
          client.batchDeleteDocumentsAsync(request);
      String operationName = future.getName();
      Operation operation = client.getOperationsClient().getOperation(operationName);
      while (!operation.getDone()) {
        Thread.sleep(2000);
        operation = client.getOperationsClient().getOperation(operationName);
      }
      if (operation.hasError()) {
        throw new IllegalStateException(
            "BatchDeleteDocuments operation failed: " + operation.getError().getMessage());
      }
      System.out.println("Documents deleted successfully. Operation: " + operationName);
    }
  }
}
// [END documentai_v1beta3_documentservice_documents_batchdelete]