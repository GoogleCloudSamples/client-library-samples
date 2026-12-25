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

package com.google.cloud.discoveryengine.v1beta;

// [START discoveryengine_v1beta_documentservice_document_update]
import com.google.cloud.discoveryengine.v1beta.Document;
import com.google.cloud.discoveryengine.v1beta.DocumentName;
import com.google.cloud.discoveryengine.v1beta.DocumentServiceClient;
import com.google.cloud.discoveryengine.v1beta.UpdateDocumentRequest;
import com.google.protobuf.FieldMask;
import com.google.protobuf.Struct;
import com.google.protobuf.Value;
import java.io.IOException;

public class UpdateDocument {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    String branchId = "example-branch_id";
    String documentId = "example-document_id";
    updateDocument(projectId, locationId, dataStoreId, branchId, documentId);
  }

  public static void updateDocument(
      String projectId,
      String locationId,
      String dataStoreId,
      String branchId,
      String documentId)
      throws Exception {
    try (DocumentServiceClient client = DocumentServiceClient.create()) {
      Document document =
          Document.newBuilder()
              .setName(
                  DocumentName.ofProjectLocationDataStoreBranchDocumentName(
                          projectId, locationId, dataStoreId, branchId, documentId)
                      .toString())
              .setStructData(
                  Struct.newBuilder()
                      .putFields(
                          "title",
                          Value.newBuilder().setStringValue("Updated Title").build())
                      .build())
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("struct_data").build();

      UpdateDocumentRequest request =
          UpdateDocumentRequest.newBuilder()
              .setDocument(document)
              .setUpdateMask(updateMask)
              .build();

      Document response = client.updateDocument(request);
      System.out.println("Updated document: " + response.getName());
    }
  }
}
// [END discoveryengine_v1beta_documentservice_document_update]