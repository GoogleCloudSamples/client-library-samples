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

// [START vectorsearch_v1_vectorsearchservice_index_update]
import com.google.cloud.vectorsearch.v1.Index;
import com.google.cloud.vectorsearch.v1.VectorSearchServiceClient;
import com.google.cloud.vectorsearch.v1.VectorSearchServiceSettings;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateIndex {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String collectionId = "example-collection-id";
    String indexId = "example-index-id";
    updateIndex(projectId, locationId, collectionId, indexId);
  }

  // Updates the display name of an existing Vector Search index.
  public static void updateIndex(
      String projectId, String locationId, String collectionId, String indexId) throws Exception {
    VectorSearchServiceSettings settings = VectorSearchServiceSettings.newHttpJsonBuilder().build();
    try (VectorSearchServiceClient client = VectorSearchServiceClient.create(settings)) {
      Index index =
          Index.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/collections/%s/indexes/%s",
                      projectId, locationId, collectionId, indexId))
              .setDisplayName("Updated Example Display Name")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      Index response = client.updateIndexAsync(index, updateMask).get();
      System.out.printf("Updated index: %s%n", response.getName());
      System.out.printf("Display name: %s%n", response.getDisplayName());
    }
  }
}
// [END vectorsearch_v1_vectorsearchservice_index_update]