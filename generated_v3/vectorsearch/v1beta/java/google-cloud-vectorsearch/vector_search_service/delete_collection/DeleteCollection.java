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

package com.google.cloud.vectorsearch.v1beta;

// [START vectorsearch_v1beta_vectorsearchservice_collection_delete]
import com.google.cloud.vectorsearch.v1beta.CollectionName;
import com.google.cloud.vectorsearch.v1beta.VectorSearchServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteCollection {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String collectionId = "example-collection_id";
    deleteCollection(projectId, locationId, collectionId);
  }

  public static void deleteCollection(String projectId, String locationId, String collectionId)
      throws Exception {
    try (VectorSearchServiceClient client = VectorSearchServiceClient.create()) {
      String name = CollectionName.of(projectId, locationId, collectionId).toString();

      // Deleting a collection is a long-running operation.
      client.deleteCollectionAsync(name).get(5, TimeUnit.MINUTES);
      System.out.printf("Deleted collection: %s%n", name);
    }
  }
}
// [END vectorsearch_v1beta_vectorsearchservice_collection_delete]