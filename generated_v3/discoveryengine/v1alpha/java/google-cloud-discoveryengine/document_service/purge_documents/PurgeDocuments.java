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

// [START discoveryengine_v1alpha_documentservice_purge_documents]
import com.google.cloud.discoveryengine.v1alpha.BranchName;
import com.google.cloud.discoveryengine.v1alpha.DocumentServiceClient;
import com.google.cloud.discoveryengine.v1alpha.PurgeDocumentsRequest;
import com.google.cloud.discoveryengine.v1alpha.PurgeDocumentsResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class PurgeDocuments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    String branchId = "default_branch";
    purgeDocuments(projectId, locationId, dataStoreId, branchId);
  }

  public static void purgeDocuments(
      String projectId, String locationId, String dataStoreId, String branchId)
      throws Exception {
    try (DocumentServiceClient client = DocumentServiceClient.create()) {
      String filter = "*";
      String parent = BranchName.of(projectId, locationId, dataStoreId, branchId).toString();

      PurgeDocumentsRequest request =
          PurgeDocumentsRequest.newBuilder()
              .setParent(parent)
              .setFilter(filter)
              .build();

      PurgeDocumentsResponse response = client.purgeDocumentsAsync(request).get();
      System.out.format("Purge completed: %d documents purged.%n", response.getPurgeCount());
    }
  }
}
// [END discoveryengine_v1alpha_documentservice_purge_documents]