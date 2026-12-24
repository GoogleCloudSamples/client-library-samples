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

// [START vectorsearch_v1_dataobjectsearchservice_dataobjects_search]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.vectorsearch.v1.DataObjectSearchServiceClient;
import com.google.cloud.vectorsearch.v1.DataObjectSearchServiceClient.SearchDataObjectsPagedResponse;
import com.google.cloud.vectorsearch.v1.DenseVector;
import com.google.cloud.vectorsearch.v1.SearchDataObjectsRequest;
import com.google.cloud.vectorsearch.v1.SearchResult;
import com.google.cloud.vectorsearch.v1.VectorSearch;

public class SearchDataObjects {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String collectionId = "example-collection-id";
    searchDataObjects(projectId, locationId, collectionId);
  }

  public static void searchDataObjects(String projectId, String locationId, String collectionId)
      throws Exception {
    try (DataObjectSearchServiceClient client = DataObjectSearchServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/collections/%s", projectId, locationId, collectionId);

      DenseVector denseVector =
          DenseVector.newBuilder()
              .addValues(0.1f)
              .addValues(0.2f)
              .addValues(0.3f)
              .build();

      VectorSearch vectorSearch =
          VectorSearch.newBuilder()
              .setVector(denseVector)
              .setSearchField("embedding")
              .setTopK(10)
              .build();

      SearchDataObjectsRequest request =
          SearchDataObjectsRequest.newBuilder()
              .setParent(parent)
              .setVectorSearch(vectorSearch)
              .build();

      SearchDataObjectsPagedResponse response = client.searchDataObjects(request);
      for (SearchResult result : response.iterateAll()) {
        System.out.printf(
            "Found data object: %s with distance: %f%n",
            result.getDataObject().getName(), result.getDistance());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: SearchDataObjects request failed for collection "
              + collectionId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END vectorsearch_v1_dataobjectsearchservice_dataobjects_search]