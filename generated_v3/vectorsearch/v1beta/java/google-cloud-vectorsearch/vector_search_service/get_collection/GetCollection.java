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

// [START vectorsearch_v1beta_vectorsearchservice_collection_get]
import com.google.cloud.vectorsearch.v1beta.Collection;
import com.google.cloud.vectorsearch.v1beta.CollectionName;
import com.google.cloud.vectorsearch.v1beta.VectorSearchServiceClient;

public class GetCollection {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String collectionId = "example-collection_id";
    getCollection(projectId, locationId, collectionId);
  }

  public static void getCollection(String projectId, String locationId, String collectionId)
      throws Exception {
    // Initialize the Vector Search client.
    try (VectorSearchServiceClient client = VectorSearchServiceClient.create()) {
      String name = CollectionName.of(projectId, locationId, collectionId).toString();

      Collection response = client.getCollection(name);
      System.out.println("Retrieved collection: " + response.getName());
    }
  }
}
// [END vectorsearch_v1beta_vectorsearchservice_collection_get]