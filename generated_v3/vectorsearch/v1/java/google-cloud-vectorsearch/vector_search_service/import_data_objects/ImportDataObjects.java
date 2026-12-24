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

package com.google.cloud.vectorsearch.v1;

// [START vectorsearch_v1_vectorsearchservice_import_data_objects]
import com.google.cloud.vectorsearch.v1.ImportDataObjectsRequest;
import com.google.cloud.vectorsearch.v1.VectorSearchServiceClient;
import com.google.cloud.vectorsearch.v1.VectorSearchServiceSettings;
import com.google.longrunning.Operation;
import java.time.Duration;

public class ImportDataObjects {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String collectionId = "example-collection-id";
    String bucketName = "example-bucket";
    importDataObjects(projectId, locationId, collectionId, bucketName);
  }

  /** Imports data objects from Cloud Storage into a Vector Search collection. */
  public static void importDataObjects(
      String projectId, String locationId, String collectionId, String bucketName)
      throws Exception {
    VectorSearchServiceSettings settings =
        VectorSearchServiceSettings.newHttpJsonBuilder().build();
    try (VectorSearchServiceClient client = VectorSearchServiceClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/collections/%s", projectId, locationId, collectionId);

      ImportDataObjectsRequest.GcsImportConfig gcsImport =
          ImportDataObjectsRequest.GcsImportConfig.newBuilder()
              .setContentsUri(String.format("gs://%s/data/", bucketName))
              .setErrorUri(String.format("gs://%s/errors/", bucketName))
              .build();

      ImportDataObjectsRequest request =
          ImportDataObjectsRequest.newBuilder()
              .setName(name)
              .setGcsImport(gcsImport)
              .build();

      // Start the long-running operation and poll until completion.
      Operation operation = client.importDataObjectsCallable().call(request);
      long deadlineMillis = System.currentTimeMillis() + Duration.ofMinutes(20).toMillis();
      while (!operation.getDone()) {
        if (System.currentTimeMillis() > deadlineMillis) {
          throw new RuntimeException(
              "Timed out waiting for import operation: " + operation.getName());
        }
        Thread.sleep(10000);
        operation = client.getHttpJsonOperationsClient().getOperation(operation.getName());
      }

      if (operation.hasError()) {
        throw new RuntimeException(
            "ImportDataObjects operation failed: " + operation.getError().getMessage());
      }

      System.out.printf(
          "Imported data objects to collection %s. Operation: %s%n", name, operation.getName());
    }
  }
}
// [END vectorsearch_v1_vectorsearchservice_import_data_objects]