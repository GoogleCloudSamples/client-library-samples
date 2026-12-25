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

// [START discoveryengine_v1alpha_documentservice_documents_list]
import com.google.cloud.discoveryengine.v1alpha.BranchName;
import com.google.cloud.discoveryengine.v1alpha.Document;
import com.google.cloud.discoveryengine.v1alpha.DocumentServiceClient;
import com.google.cloud.discoveryengine.v1alpha.ListDocumentsRequest;

public class ListDocuments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    String branchId = "example-branch_id";
    listDocuments(projectId, locationId, dataStoreId, branchId);
  }

  public static void listDocuments(
      String projectId, String locationId, String dataStoreId, String branchId) throws Exception {
    try (DocumentServiceClient client = DocumentServiceClient.create()) {
      String parent =
          BranchName.ofProjectLocationDataStoreBranchName(
                  projectId, locationId, dataStoreId, branchId)
              .toString();

      ListDocumentsRequest request =
          ListDocumentsRequest.newBuilder()
              .setParent(parent)
              .build();

      for (Document document : client.listDocuments(request).iterateAll()) {
        System.out.println("Document ID: " + document.getId());
        System.out.println("Document Name: " + document.getName());
      }
    }
  }
}
// [END discoveryengine_v1alpha_documentservice_documents_list]