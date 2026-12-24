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

// [START discoveryengine_v1_documentservice_purge_documents]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.discoveryengine.v1.DocumentServiceClient;
import com.google.cloud.discoveryengine.v1.PurgeDocumentsMetadata;
import com.google.cloud.discoveryengine.v1.PurgeDocumentsRequest;
import com.google.cloud.discoveryengine.v1.PurgeDocumentsResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class PurgeDocuments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    String branchId = "example-branch_id";
    purgeDocuments(projectId, locationId, dataStoreId, branchId);
  }

  public static void purgeDocuments(
      String projectId, String locationId, String dataStoreId, String branchId)
      throws Exception {
    try (DocumentServiceClient client = DocumentServiceClient.create()) {
      String filter = "*";
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s/branches/%s",
              projectId, locationId, dataStoreId, branchId);
      boolean force = true;

      PurgeDocumentsRequest request =
          PurgeDocumentsRequest.newBuilder()
              .setParent(parent)
              .setFilter(filter)
              .setForce(force)
              .build();

      OperationFuture<PurgeDocumentsResponse, PurgeDocumentsMetadata> future =
          client.purgeDocumentsAsync(request);

      // Long-running operations take time; wait for the operation to complete.
      PurgeDocumentsResponse response = future.get();
      System.out.printf("Purged %d documents.%n", response.getPurgeCount());
    }
  }
}
// [END discoveryengine_v1_documentservice_purge_documents]