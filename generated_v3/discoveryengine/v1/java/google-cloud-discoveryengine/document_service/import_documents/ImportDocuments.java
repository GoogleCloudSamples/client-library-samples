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

// [START discoveryengine_v1_documentservice_import_documents]
import com.google.cloud.discoveryengine.v1.BranchName;
import com.google.cloud.discoveryengine.v1.Document;
import com.google.cloud.discoveryengine.v1.DocumentServiceClient;
import com.google.cloud.discoveryengine.v1.ImportDocumentsRequest;
import com.google.cloud.discoveryengine.v1.ImportDocumentsResponse;
import com.google.protobuf.Struct;
import com.google.protobuf.Value;
import java.util.concurrent.TimeUnit;

public class ImportDocuments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataStoreId = "example-data-store-id";
    String branchId = "example-branch-id";
    importDocuments(projectId, locationId, dataStoreId, branchId);
  }

  public static void importDocuments(
      String projectId, String locationId, String dataStoreId, String branchId) throws Exception {
    try (DocumentServiceClient client = DocumentServiceClient.create()) {
      String parent = BranchName.of(projectId, locationId, dataStoreId, branchId).toString();

      Document document =
          Document.newBuilder()
              .setId("example-doc-1")
              .setStructData(
                  Struct.newBuilder()
                      .putFields(
                          "title",
                          Value.newBuilder().setStringValue("example-title").build())
                      .build())
              .build();

      ImportDocumentsRequest.InlineSource inlineSource =
          ImportDocumentsRequest.InlineSource.newBuilder().addDocuments(document).build();

      ImportDocumentsRequest request =
          ImportDocumentsRequest.newBuilder()
              .setParent(parent)
              .setInlineSource(inlineSource)
              .build();

      // Long-running operations require waiting for completion.
      ImportDocumentsResponse response =
          client.importDocumentsAsync(request).get(5, TimeUnit.MINUTES);

      if (response.getErrorSamplesCount() > 0) {
        throw new RuntimeException(
            "Import documents failed: " + response.getErrorSamples(0).getMessage());
      }

      System.out.printf("Parent: %s%n", parent);
      System.out.printf("Imported documents: %d%n", inlineSource.getDocumentsCount());
    }
  }
}
// [END discoveryengine_v1_documentservice_import_documents]