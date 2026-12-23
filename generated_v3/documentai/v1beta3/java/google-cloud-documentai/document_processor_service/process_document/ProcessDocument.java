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

// [START documentai_v1beta3_documentprocessorservice_process_document]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.documentai.v1beta3.Document;
import com.google.cloud.documentai.v1beta3.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1beta3.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1beta3.ProcessRequest;
import com.google.cloud.documentai.v1beta3.ProcessResponse;
import com.google.cloud.documentai.v1beta3.ProcessorName;
import com.google.cloud.documentai.v1beta3.RawDocument;
import com.google.protobuf.ByteString;
import java.io.IOException;

public class ProcessDocument {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String processorId = "example-processor-id";
    processDocument(projectId, locationId, processorId);
  }

  public static void processDocument(String projectId, String locationId, String processorId)
      throws Exception {
    // Configure regional endpoint for Document AI processing
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentProcessorServiceSettings settings =
        DocumentProcessorServiceSettings.newBuilder().setEndpoint(endpoint).build();

    try (DocumentProcessorServiceClient client = DocumentProcessorServiceClient.create(settings)) {
      String name = ProcessorName.of(projectId, locationId, processorId).toString();

      // Construct a minimal valid 1-page PDF document
      String minimalPdf =
          "%PDF-1.4\n"
              + "1 0 obj<</Type/Catalog/Pages 2 0 R>>endobj\n"
              + "2 0 obj<</Type/Pages/Count 1/Kids[3 0 R]>>endobj\n"
              + "3 0 obj<</Type/Page/MediaBox[0 0 612 792]/Parent 2 0 R>>endobj\n"
              + "xref\n"
              + "0 4\n"
              + "0000000000 65535 f \n"
              + "0000000009 00000 n \n"
              + "0000000052 00000 n \n"
              + "0000000101 00000 n \n"
              + "trailer<</Size 4/Root 1 0 R>>\n"
              + "startxref\n"
              + "166\n"
              + "%%EOF\n";

      RawDocument rawDocument =
          RawDocument.newBuilder()
              .setContent(ByteString.copyFromUtf8(minimalPdf))
              .setMimeType("application/pdf")
              .build();

      ProcessRequest request =
          ProcessRequest.newBuilder().setName(name).setRawDocument(rawDocument).build();

      ProcessResponse response = client.processDocument(request);
      Document document = response.getDocument();

      System.out.println("Document processed successfully.");
      System.out.println("Text length: " + document.getText().length());
    } catch (ApiException e) {
      System.err.println(
          "Error: ProcessDocument request failed for processor "
              + processorId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create DocumentProcessorServiceClient: " + e.getMessage());
    }
  }
}
// [END documentai_v1beta3_documentprocessorservice_process_document]