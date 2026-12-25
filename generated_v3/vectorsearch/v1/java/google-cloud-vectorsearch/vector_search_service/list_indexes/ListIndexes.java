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

// [START vectorsearch_v1_vectorsearchservice_indexes_list]
import com.google.cloud.vectorsearch.v1.Index;
import com.google.cloud.vectorsearch.v1.VectorSearchServiceClient;
import com.google.cloud.vectorsearch.v1.VectorSearchServiceSettings;
import java.io.IOException;

public class ListIndexes {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String collectionId = "example-collection-id";
    listIndexes(projectId, locationId, collectionId);
  }

  public static void listIndexes(String projectId, String locationId, String collectionId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    VectorSearchServiceSettings settings = VectorSearchServiceSettings.newHttpJsonBuilder().build();
    try (VectorSearchServiceClient client = VectorSearchServiceClient.create(settings)) {
      String parent =
          String.format(
              "projects/%s/locations/%s/collections/%s", projectId, locationId, collectionId);

      for (Index index : client.listIndexes(parent).iterateAll()) {
        System.out.println("Index name: " + index.getName());
        System.out.println("Index display name: " + index.getDisplayName());
      }
    }
  }
}
// [END vectorsearch_v1_vectorsearchservice_indexes_list]