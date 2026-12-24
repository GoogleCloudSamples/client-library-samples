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

// [START documentai_v1beta3_documentprocessorservice_batch_process_documents]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.documentai.v1beta3.BatchDocumentsInputConfig;
import com.google.cloud.documentai.v1beta3.BatchProcessMetadata;
import com.google.cloud.documentai.v1beta3.BatchProcessRequest;
import com.google.cloud.documentai.v1beta3.BatchProcessResponse;
import com.google.cloud.documentai.v1beta3.DocumentOutputConfig;
import com.google.cloud.documentai.v1beta3.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1beta3.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1beta3.GcsDocument;
import com.google.cloud.documentai.v1beta3.GcsDocuments;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class BatchProcessDocuments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String processorId = "example-processor-id";
    String gcsInputUri = "gs://example-bucket/input.pdf";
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
          String.format("projects/%s/locations/%s/processors/%s", projectId, locationId, processorId);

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
          DocumentOutputConfig.GcsOutputConfig.newBuilder().setGcsUri(gcsOutputUri).build();

      DocumentOutputConfig documentOutputConfig =
          DocumentOutputConfig.newBuilder().setGcsOutputConfig(gcsOutputConfig).build();

      BatchProcessRequest request =
          BatchProcessRequest.newBuilder()
              .setName(name)
              .setInputDocuments(inputDocuments)
              .setDocumentOutputConfig(documentOutputConfig)
              .build();

      OperationFuture<BatchProcessResponse, BatchProcessMetadata> future =
          client.batchProcessDocumentsAsync(request);

      BatchProcessResponse response = future.get(10, TimeUnit.MINUTES);
      System.out.println("Batch process completed successfully: " + response);
    } catch (ApiException e) {
      System.err.println(
          "Error: BatchProcessDocuments request failed for processor "
              + processorId
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: BatchProcessDocuments operation failed for processor "
              + processorId
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: BatchProcessDocuments operation was interrupted for processor "
              + processorId
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: BatchProcessDocuments operation timed out for processor "
              + processorId
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create DocumentProcessorServiceClient for location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END documentai_v1beta3_documentprocessorservice_batch_process_documents]