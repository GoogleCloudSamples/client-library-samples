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

// [START vectorsearch_v1beta_vectorsearchservice_collection_create]
import com.google.cloud.vectorsearch.v1beta.Collection;
import com.google.cloud.vectorsearch.v1beta.VectorSearchServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateCollection {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String collectionId = "example-collection-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    createCollection(collectionId, projectId, locationId);
  }

  public static void createCollection(String collectionId, String projectId, String locationId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (VectorSearchServiceClient client = VectorSearchServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      Collection collection =
          Collection.newBuilder()
              .setDisplayName("Example Collection")
              .setDescription("Example collection for vector search")
              .putVectorSchema(
                  "embedding",
                  VectorField.newBuilder()
                      .setDenseVector(DenseVectorField.newBuilder().setDimensions(768).build())
                      .build())
              .build();

      Collection response =
          client.createCollectionAsync(parent, collection, collectionId).get(5, TimeUnit.MINUTES);

      System.out.println("Created collection: " + response.getName());
    }
  }
}
// [END vectorsearch_v1beta_vectorsearchservice_collection_create]