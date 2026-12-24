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

package com.google.cloud.documentai.v1;

// [START documentai_v1_documentprocessorservice_batch_process_documents]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.documentai.v1.BatchDocumentsInputConfig;
import com.google.cloud.documentai.v1.BatchProcessRequest;
import com.google.cloud.documentai.v1.BatchProcessResponse;
import com.google.cloud.documentai.v1.DocumentOutputConfig;
import com.google.cloud.documentai.v1.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1.GcsDocument;
import com.google.cloud.documentai.v1.GcsDocuments;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class BatchProcessDocuments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String processorId = "example-processor_id";
    String gcsInputUri = "gs://example-bucket/document.pdf";
    String gcsOutputUri = "gs://example-bucket/output/";
    batchProcessDocuments(projectId, locationId, processorId, gcsInputUri, gcsOutputUri);
  }

  public static void batchProcessDocuments(
      String projectId,
      String locationId,
      String processorId,
      String gcsInputUri,
      String gcsOutputUri)
      throws Exception {
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentProcessorServiceSettings settings =
        DocumentProcessorServiceSettings.newBuilder().setEndpoint(endpoint).build();

    try (DocumentProcessorServiceClient client = DocumentProcessorServiceClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/processors/%s", projectId, locationId, processorId);

      GcsDocument gcsDocument =
          GcsDocument.newBuilder()
              .setGcsUri(gcsInputUri)
              .setMimeType("application/pdf")
              .build();
      GcsDocuments gcsDocuments =
          GcsDocuments.newBuilder().addDocuments(gcsDocument).build();
      BatchDocumentsInputConfig inputDocuments =
          BatchDocumentsInputConfig.newBuilder().setGcsDocuments(gcsDocuments).build();

      DocumentOutputConfig.GcsOutputConfig gcsOutputConfig =
          DocumentOutputConfig.GcsOutputConfig.newBuilder()
              .setGcsUri(gcsOutputUri)
              .build();
      DocumentOutputConfig documentOutputConfig =
          DocumentOutputConfig.newBuilder().setGcsOutputConfig(gcsOutputConfig).build();

      BatchProcessRequest request =
          BatchProcessRequest.newBuilder()
              .setName(name)
              .setInputDocuments(inputDocuments)
              .setDocumentOutputConfig(documentOutputConfig)
              .build();

      BatchProcessResponse response = client.batchProcessDocumentsAsync(request).get();
      System.out.println("Batch process operation completed successfully.");
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: BatchProcessDocuments operation failed for processor %s in project %s at location %s: %s",
              processorId, projectId, locationId, e.getMessage()));
    } catch (ExecutionException e) {
      System.err.println(
          String.format(
              "Error: BatchProcessDocuments operation failed during execution for processor %s in project %s at location %s: %s",
              processorId, projectId, locationId, e.getMessage()));
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          String.format(
              "Error: BatchProcessDocuments operation was interrupted for processor %s in project %s at location %s: %s",
              processorId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END documentai_v1_documentprocessorservice_batch_process_documents]