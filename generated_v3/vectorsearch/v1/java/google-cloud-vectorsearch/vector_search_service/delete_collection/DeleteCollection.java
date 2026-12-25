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

// [START vectorsearch_v1_vectorsearchservice_collection_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.vectorsearch.v1.CollectionName;
import com.google.cloud.vectorsearch.v1.VectorSearchServiceClient;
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
    // Initialize the client that manages collections.
    try (VectorSearchServiceClient client = VectorSearchServiceClient.create()) {
      String name = CollectionName.of(projectId, locationId, collectionId).toString();

      // DeleteCollection is a long-running operation; wait for it to complete.
      client.deleteCollectionAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted collection: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteCollection request failed for collection "
              + collectionId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: " + cause.getMessage());
      } else if (cause instanceof ApiException) {
        System.err.println(
            "Error: DeleteCollection request failed for collection "
                + collectionId
                + " in location "
                + locationId
                + " and project "
                + projectId
                + ": "
                + cause.getMessage());
      } else {
        System.err.println(
            "Error: DeleteCollection operation failed for collection "
                + collectionId
                + " in location "
                + locationId
                + " and project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      System.err.println(
          "Error: DeleteCollection operation was interrupted for collection "
              + collectionId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: DeleteCollection operation timed out for collection "
              + collectionId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create VectorSearchServiceClient: " + e.getMessage());
    }
  }
}
// [END vectorsearch_v1_vectorsearchservice_collection_delete]