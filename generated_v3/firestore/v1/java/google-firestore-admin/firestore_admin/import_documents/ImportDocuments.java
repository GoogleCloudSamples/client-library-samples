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

// [START firestore_v1_firestoreadmin_import_documents]
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.firestore.admin.v1.DatabaseName;
import com.google.firestore.admin.v1.ImportDocumentsRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class ImportDocuments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String databaseId = "example-database-id";
    String inputUriPrefix = "gs://example-bucket/example-export";
    importDocuments(projectId, databaseId, inputUriPrefix);
  }

  /** Imports documents from Cloud Storage into a Cloud Firestore database. */
  public static void importDocuments(String projectId, String databaseId, String inputUriPrefix)
      throws IOException, InterruptedException, ExecutionException {
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      String name = DatabaseName.of(projectId, databaseId).toString();

      ImportDocumentsRequest request =
          ImportDocumentsRequest.newBuilder()
              .setName(name)
              .setInputUriPrefix(inputUriPrefix)
              .build();

      // Initiate the long-running operation and wait for completion.
      client.importDocumentsAsync(request).get();
      System.out.println("Imported documents from: " + inputUriPrefix);
    }
  }
}
// [END firestore_v1_firestoreadmin_import_documents]