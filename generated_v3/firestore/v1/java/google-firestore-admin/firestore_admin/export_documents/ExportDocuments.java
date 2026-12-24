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

// [START firestore_v1_firestoreadmin_export_documents]
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.firestore.admin.v1.DatabaseName;
import com.google.firestore.admin.v1.ExportDocumentsRequest;
import com.google.firestore.admin.v1.ExportDocumentsResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class ExportDocuments {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String databaseId = "(default)";
    String outputUriPrefix = "gs://example-bucket/exports";
    exportDocuments(projectId, databaseId, outputUriPrefix);
  }

  public static void exportDocuments(String projectId, String databaseId, String outputUriPrefix)
      throws IOException, ExecutionException, InterruptedException {
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      String name = DatabaseName.of(projectId, databaseId).toString();
      ExportDocumentsRequest request =
          ExportDocumentsRequest.newBuilder()
              .setName(name)
              .setOutputUriPrefix(outputUriPrefix)
              .build();

      ExportDocumentsResponse response = client.exportDocumentsAsync(request).get();
      System.out.println("Exported documents to: " + response.getOutputUriPrefix());
    }
  }
}
// [END firestore_v1_firestoreadmin_export_documents]