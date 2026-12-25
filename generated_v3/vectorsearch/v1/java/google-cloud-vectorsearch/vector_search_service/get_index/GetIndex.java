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

// [START vectorsearch_v1_vectorsearchservice_index_get]
import com.google.cloud.vectorsearch.v1.GetIndexRequest;
import com.google.cloud.vectorsearch.v1.Index;
import com.google.cloud.vectorsearch.v1.IndexName;
import com.google.cloud.vectorsearch.v1.VectorSearchServiceClient;
import java.io.IOException;

public class GetIndex {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String collectionId = "example-collection_id";
    String indexId = "example-index_id";
    getIndex(projectId, locationId, collectionId, indexId);
  }

  public static void getIndex(
      String projectId, String locationId, String collectionId, String indexId) throws Exception {
    try (VectorSearchServiceClient client = VectorSearchServiceClient.create()) {
      String name = IndexName.of(projectId, locationId, collectionId, indexId).toString();
      GetIndexRequest request = GetIndexRequest.newBuilder().setName(name).build();
      Index response = client.getIndex(request);
      System.out.println("Retrieved index: " + response.getName());
    }
  }
}
// [END vectorsearch_v1_vectorsearchservice_index_get]