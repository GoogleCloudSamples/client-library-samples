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

// [START discoveryengine_v1beta_documentservice_import_documents]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.discoveryengine.v1beta.BranchName;
import com.google.cloud.discoveryengine.v1beta.Document;
import com.google.cloud.discoveryengine.v1beta.DocumentServiceClient;
import com.google.cloud.discoveryengine.v1beta.ImportDocumentsMetadata;
import com.google.cloud.discoveryengine.v1beta.ImportDocumentsRequest;
import com.google.cloud.discoveryengine.v1beta.ImportDocumentsResponse;
import com.google.protobuf.Struct;
import com.google.protobuf.Value;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ImportDocuments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String dataStoreId = "example-data-store-id";
    String branchId = "0";
    importDocuments(projectId, locationId, dataStoreId, branchId);
  }

  /** Imports inline documents into a Discovery Engine data store branch. */
  public static void importDocuments(
      String projectId, String locationId, String dataStoreId, String branchId) throws Exception {
    try (DocumentServiceClient client = DocumentServiceClient.create()) {
      String parent =
          BranchName.ofProjectLocationDataStoreBranchName(
                  projectId, locationId, dataStoreId, branchId)
              .toString();

      Struct structData =
          Struct.newBuilder()
              .putFields("title", Value.newBuilder().setStringValue("Example Document").build())
              .build();

      Document document =
          Document.newBuilder()
              .setId("example-document-id")
              .setStructData(structData)
              .build();

      ImportDocumentsRequest.InlineSource inlineSource =
          ImportDocumentsRequest.InlineSource.newBuilder()
              .addDocuments(document)
              .build();

      ImportDocumentsRequest request =
          ImportDocumentsRequest.newBuilder()
              .setParent(parent)
              .setInlineSource(inlineSource)
              .build();

      OperationFuture<ImportDocumentsResponse, ImportDocumentsMetadata> future =
          client.importDocumentsAsync(request);

      // Block until the long-running operation reaches completion.
      ImportDocumentsResponse response = future.get(300, TimeUnit.SECONDS);

      if (response.getErrorSamplesCount() > 0) {
        String errorMessage = response.getErrorSamples(0).getMessage();
        System.err.printf(
            "error: importDocuments failed for project=%s location=%s dataStore=%s branch=%s: %s%n",
            projectId, locationId, dataStoreId, branchId, errorMessage);
        throw new RuntimeException("Document import failed: " + errorMessage);
      }

      System.out.printf("Imported documents into %s%n", parent);
      System.out.printf("Document count: %d%n", inlineSource.getDocumentsCount());
    }
  }
}
// [END discoveryengine_v1beta_documentservice_import_documents]