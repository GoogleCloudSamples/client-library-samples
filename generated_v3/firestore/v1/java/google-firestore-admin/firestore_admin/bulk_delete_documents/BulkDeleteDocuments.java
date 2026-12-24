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

package com.google.cloud.firestore.v1;

// [START firestore_v1_firestoreadmin_bulk_delete_documents]
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.firestore.admin.v1.BulkDeleteDocumentsRequest;
import com.google.firestore.admin.v1.DatabaseName;
import java.util.concurrent.TimeUnit;

public class BulkDeleteDocuments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String databaseId = "example-database-id";
    String collectionIds = "example-collection-id";
    bulkDeleteDocuments(projectId, databaseId, collectionIds);
  }

  public static void bulkDeleteDocuments(String projectId, String databaseId, String collectionIds)
      throws Exception {
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      String name = DatabaseName.of(projectId, databaseId).toString();

      BulkDeleteDocumentsRequest request =
          BulkDeleteDocumentsRequest.newBuilder()
              .setName(name)
              .addCollectionIds(collectionIds)
              .build();

      // Initiate the long-running bulk delete operation and await completion.
      client.bulkDeleteDocumentsAsync(request).get(15, TimeUnit.MINUTES);

      System.out.printf("Bulk delete operation completed successfully for database: %s%n", name);
    }
  }
}
// [END firestore_v1_firestoreadmin_bulk_delete_documents]