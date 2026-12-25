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

// [START documentai_v1beta3_documentservice_document_get]
import com.google.cloud.documentai.v1beta3.Document;
import com.google.cloud.documentai.v1beta3.DocumentId;
import com.google.cloud.documentai.v1beta3.DocumentServiceClient;
import com.google.cloud.documentai.v1beta3.DocumentServiceSettings;
import com.google.cloud.documentai.v1beta3.GetDocumentRequest;
import com.google.cloud.documentai.v1beta3.GetDocumentResponse;
import java.io.IOException;

public class GetDocument {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us";
    String processorId = "example-processor-id";
    String docId = "example-document-id";
    getDocument(projectId, locationId, processorId, docId);
  }

  /**
   * Retrieves a document from a Document AI processor dataset.
   */
  public static void getDocument(
      String projectId, String locationId, String processorId, String docId) throws IOException {
    // Configure regional HTTP/JSON endpoint for Document AI
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentServiceSettings settings =
        DocumentServiceSettings.newHttpJsonBuilder().setEndpoint(endpoint).build();

    try (DocumentServiceClient client = DocumentServiceClient.create(settings)) {
      String dataset =
          String.format(
              "projects/%s/locations/%s/processors/%s/dataset",
              projectId, locationId, processorId);
      DocumentId documentId =
          DocumentId.newBuilder()
              .setUnmanagedDocId(
                  DocumentId.UnmanagedDocumentId.newBuilder().setDocId(docId).build())
              .build();

      GetDocumentRequest request =
          GetDocumentRequest.newBuilder()
              .setDataset(dataset)
              .setDocumentId(documentId)
              .build();

      GetDocumentResponse response = client.getDocument(request);
      Document document = response.getDocument();

      System.out.println("Document retrieved successfully.");
      System.out.println("MIME Type: " + document.getMimeType());
      System.out.println("Document URI: " + document.getUri());
    }
  }
}
// [END documentai_v1beta3_documentservice_document_get]