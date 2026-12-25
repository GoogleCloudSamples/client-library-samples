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

// [START discoveryengine_v1_documentservice_documents_list]
import com.google.cloud.discoveryengine.v1.BranchName;
import com.google.cloud.discoveryengine.v1.Document;
import com.google.cloud.discoveryengine.v1.DocumentServiceClient;

public class ListDocuments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String dataStoreId = "example-data-store-id";
    String branchId = "default_branch";
    listDocuments(projectId, locationId, dataStoreId, branchId);
  }

  public static void listDocuments(
      String projectId, String locationId, String dataStoreId, String branchId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DocumentServiceClient client = DocumentServiceClient.create()) {
      String parent =
          BranchName.ofProjectLocationDataStoreBranchName(
                  projectId, locationId, dataStoreId, branchId)
              .toString();

      DocumentServiceClient.ListDocumentsPagedResponse response = client.listDocuments(parent);

      for (Document document : response.iterateAll()) {
        System.out.println("Document ID: " + document.getId());
        System.out.println("Document Name: " + document.getName());
      }
    }
  }
}
// [END discoveryengine_v1_documentservice_documents_list]