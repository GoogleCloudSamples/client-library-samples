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

package com.google.cloud.discoveryengine.v1;

// [START discoveryengine_v1_documentservice_document_get]
import com.google.cloud.discoveryengine.v1.Document;
import com.google.cloud.discoveryengine.v1.DocumentName;
import com.google.cloud.discoveryengine.v1.DocumentServiceClient;
import com.google.cloud.discoveryengine.v1.GetDocumentRequest;
import java.io.IOException;

public class GetDocument {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    String branchId = "example-branch_id";
    String documentId = "example-document_id";
    getDocument(projectId, locationId, dataStoreId, branchId, documentId);
  }

  public static void getDocument(
      String projectId,
      String locationId,
      String dataStoreId,
      String branchId,
      String documentId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DocumentServiceClient client = DocumentServiceClient.create()) {
      String name =
          DocumentName.ofProjectLocationDataStoreBranchDocumentName(
                  projectId, locationId, dataStoreId, branchId, documentId)
              .toString();

      GetDocumentRequest request =
          GetDocumentRequest.newBuilder()
              .setName(name)
              .build();

      Document response = client.getDocument(request);
      System.out.println("Document retrieved: " + response.getName());
      System.out.println("Document ID: " + response.getId());
    }
  }
}
// [END discoveryengine_v1_documentservice_document_get]