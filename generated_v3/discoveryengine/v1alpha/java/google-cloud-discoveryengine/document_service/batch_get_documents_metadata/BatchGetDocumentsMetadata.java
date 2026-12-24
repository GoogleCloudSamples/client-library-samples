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

package com.google.cloud.discoveryengine.v1alpha;

// [START discoveryengine_v1alpha_documentservice_batch_get_documents_metadata]
import com.google.cloud.discoveryengine.v1alpha.BatchGetDocumentsMetadataRequest;
import com.google.cloud.discoveryengine.v1alpha.BatchGetDocumentsMetadataRequest.Matcher;
import com.google.cloud.discoveryengine.v1alpha.BatchGetDocumentsMetadataRequest.UrisMatcher;
import com.google.cloud.discoveryengine.v1alpha.BatchGetDocumentsMetadataResponse;
import com.google.cloud.discoveryengine.v1alpha.BranchName;
import com.google.cloud.discoveryengine.v1alpha.DocumentServiceClient;

public class BatchGetDocumentsMetadata {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String dataStoreId = "example-data-store-id";
    String branchId = "default_branch";
    batchGetDocumentsMetadata(projectId, locationId, dataStoreId, branchId);
  }

  public static void batchGetDocumentsMetadata(
      String projectId, String locationId, String dataStoreId, String branchId) throws Exception {
    try (DocumentServiceClient client = DocumentServiceClient.create()) {
      Matcher matcher =
          Matcher.newBuilder()
              .setUrisMatcher(
                  UrisMatcher.newBuilder()
                      .addUris("https://example.com/document-1")
                      .build())
              .build();
      String parent =
          BranchName.ofProjectLocationDataStoreBranchName(
                  projectId, locationId, dataStoreId, branchId)
              .toString();

      BatchGetDocumentsMetadataRequest request =
          BatchGetDocumentsMetadataRequest.newBuilder()
              .setParent(parent)
              .setMatcher(matcher)
              .build();

      BatchGetDocumentsMetadataResponse response = client.batchGetDocumentsMetadata(request);

      System.out.println("Documents metadata count: " + response.getDocumentsMetadataCount());
      for (BatchGetDocumentsMetadataResponse.DocumentMetadata documentMetadata :
          response.getDocumentsMetadataList()) {
        System.out.println("Document metadata: " + documentMetadata);
      }
    }
  }
}
// [END discoveryengine_v1alpha_documentservice_batch_get_documents_metadata]