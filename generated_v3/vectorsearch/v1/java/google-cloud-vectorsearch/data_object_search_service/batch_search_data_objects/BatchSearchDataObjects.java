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

// [START vectorsearch_v1_dataobjectsearchservice_batch_search_data_objects]
import com.google.cloud.vectorsearch.v1.BatchSearchDataObjectsRequest;
import com.google.cloud.vectorsearch.v1.BatchSearchDataObjectsResponse;
import com.google.cloud.vectorsearch.v1.DataObjectSearchServiceClient;
import com.google.cloud.vectorsearch.v1.DenseVector;
import com.google.cloud.vectorsearch.v1.Search;
import com.google.cloud.vectorsearch.v1.VectorSearch;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class BatchSearchDataObjects {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String collectionId = "example-collection-id";
    batchSearchDataObjects(projectId, locationId, collectionId);
  }

  /** Searches data objects in a Vector Search collection in parallel. */
  public static void batchSearchDataObjects(
      String projectId, String locationId, String collectionId) throws Exception {
    try (DataObjectSearchServiceClient client = DataObjectSearchServiceClient.create()) {
      // Construct the parent collection resource name.
      String parent =
          String.format(
              "projects/%s/locations/%s/collections/%s", projectId, locationId, collectionId);

      // Construct a dense vector with query embedding values.
      DenseVector denseVector =
          DenseVector.newBuilder()
              .addAllValues(Arrays.asList(0.1f, 0.2f, 0.3f))
              .build();

      // Configure vector search with the target field name and vector.
      VectorSearch vectorSearch =
          VectorSearch.newBuilder()
              .setSearchField("embedding")
              .setVector(denseVector)
              .build();

      // Construct search queries to execute in parallel.
      Search search = Search.newBuilder().setVectorSearch(vectorSearch).build();
      List<Search> searches = Collections.singletonList(search);

      BatchSearchDataObjectsRequest request =
          BatchSearchDataObjectsRequest.newBuilder()
              .setParent(parent)
              .addAllSearches(searches)
              .build();

      BatchSearchDataObjectsResponse response = client.batchSearchDataObjects(request);

      System.out.println("Batch search completed successfully.");
      System.out.printf("Results count: %d%n", response.getResultsCount());
    }
  }
}
// [END vectorsearch_v1_dataobjectsearchservice_batch_search_data_objects]