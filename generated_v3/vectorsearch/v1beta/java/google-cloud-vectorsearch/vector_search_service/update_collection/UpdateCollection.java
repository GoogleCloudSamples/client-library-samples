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

// [START vectorsearch_v1beta_vectorsearchservice_collection_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.vectorsearch.v1beta.Collection;
import com.google.cloud.vectorsearch.v1beta.VectorSearchServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateCollection {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String collectionId = "example-collection_id";
    updateCollection(projectId, locationId, collectionId);
  }

  public static void updateCollection(String projectId, String locationId, String collectionId)
      throws Exception {
    try (VectorSearchServiceClient client = VectorSearchServiceClient.create()) {
      Collection collection =
          Collection.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/collections/%s",
                      projectId, locationId, collectionId))
              .setDisplayName("Updated Collection Display Name")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      // UpdateCollection is a long-running operation; wait for it to complete.
      Collection response =
          client.updateCollectionAsync(collection, updateMask).get(5, TimeUnit.MINUTES);
      System.out.println("Updated collection: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateCollection request failed for collection "
              + collectionId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END vectorsearch_v1beta_vectorsearchservice_collection_update]