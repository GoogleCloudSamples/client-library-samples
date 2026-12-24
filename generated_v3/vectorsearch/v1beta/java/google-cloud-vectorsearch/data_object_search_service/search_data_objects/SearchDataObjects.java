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

// [START vectorsearch_v1beta_dataobjectsearchservice_dataobjects_search]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.vectorsearch.v1beta.DataObjectSearchServiceClient;
import com.google.cloud.vectorsearch.v1beta.DataObjectSearchServiceClient.SearchDataObjectsPagedResponse;
import com.google.cloud.vectorsearch.v1beta.DenseVector;
import com.google.cloud.vectorsearch.v1beta.SearchDataObjectsRequest;
import com.google.cloud.vectorsearch.v1beta.VectorSearch;
import java.io.IOException;

public class SearchDataObjects {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String collectionId = "example-collection-id";
    searchDataObjects(projectId, locationId, collectionId);
  }

  public static void searchDataObjects(String projectId, String locationId, String collectionId)
      throws Exception {
    // Construct the collection parent resource name
    String parent =
        String.format(
            "projects/%s/locations/%s/collections/%s", projectId, locationId, collectionId);

    // Build the vector search query with sample dense vector values
    DenseVector denseVector =
        DenseVector.newBuilder()
            .addValues(0.1f)
            .addValues(0.2f)
            .addValues(0.3f)
            .build();

    VectorSearch vectorSearch =
        VectorSearch.newBuilder()
            .setSearchField("embedding")
            .setVector(denseVector)
            .build();

    try (DataObjectSearchServiceClient client = DataObjectSearchServiceClient.create()) {
      SearchDataObjectsRequest request =
          SearchDataObjectsRequest.newBuilder()
              .setParent(parent)
              .setVectorSearch(vectorSearch)
              .build();

      SearchDataObjectsPagedResponse response = client.searchDataObjects(request);
      System.out.println("Search data objects completed successfully.");
      for (var result : response.iterateAll()) {
        System.out.println("Result: " + result);
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the collection exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: SearchDataObjects request failed for collection "
              + collectionId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END vectorsearch_v1beta_dataobjectsearchservice_dataobjects_search]