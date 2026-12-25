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

// [START vectorsearch_v1_dataobjectservice_dataobjects_batchcreate]
import com.google.cloud.vectorsearch.v1.BatchCreateDataObjectsRequest;
import com.google.cloud.vectorsearch.v1.BatchCreateDataObjectsResponse;
import com.google.cloud.vectorsearch.v1.CreateDataObjectRequest;
import com.google.cloud.vectorsearch.v1.DataObject;
import com.google.cloud.vectorsearch.v1.DataObjectServiceClient;
import com.google.cloud.vectorsearch.v1.DataObjectServiceSettings;
import com.google.cloud.vectorsearch.v1.DenseVector;
import com.google.cloud.vectorsearch.v1.Vector;
import java.util.Arrays;
import java.util.List;

public class BatchCreateDataObjects {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String collectionId = "example-collection-id";
    batchCreateDataObjects(projectId, locationId, collectionId);
  }

  public static void batchCreateDataObjects(
      String projectId, String locationId, String collectionId) throws Exception {
    // Initialize client with Application Default Credentials using HTTP/JSON transport
    try (DataObjectServiceClient client =
        DataObjectServiceClient.create(DataObjectServiceSettings.newHttpJsonBuilder().build())) {
      String parent =
          String.format(
              "projects/%s/locations/%s/collections/%s", projectId, locationId, collectionId);

      // Assemble first data object with dense vector embeddings
      DenseVector denseVector1 =
          DenseVector.newBuilder()
              .addValues(0.1f)
              .addValues(0.2f)
              .addValues(0.3f)
              .build();
      Vector vector1 = Vector.newBuilder().setDense(denseVector1).build();
      DataObject dataObject1 =
          DataObject.newBuilder().putVectors("vector", vector1).build();
      CreateDataObjectRequest request1 =
          CreateDataObjectRequest.newBuilder()
              .setParent(parent)
              .setDataObjectId("example-data-object-1")
              .setDataObject(dataObject1)
              .build();

      // Assemble second data object with dense vector embeddings
      DenseVector denseVector2 =
          DenseVector.newBuilder()
              .addValues(0.4f)
              .addValues(0.5f)
              .addValues(0.6f)
              .build();
      Vector vector2 = Vector.newBuilder().setDense(denseVector2).build();
      DataObject dataObject2 =
          DataObject.newBuilder().putVectors("vector", vector2).build();
      CreateDataObjectRequest request2 =
          CreateDataObjectRequest.newBuilder()
              .setParent(parent)
              .setDataObjectId("example-data-object-2")
              .setDataObject(dataObject2)
              .build();

      List<CreateDataObjectRequest> requests = Arrays.asList(request1, request2);

      BatchCreateDataObjectsRequest batchRequest =
          BatchCreateDataObjectsRequest.newBuilder()
              .setParent(parent)
              .addAllRequests(requests)
              .build();

      BatchCreateDataObjectsResponse response = client.batchCreateDataObjects(batchRequest);

      System.out.printf("Created %d data objects.%n", response.getDataObjectsCount());
      for (DataObject dataObject : response.getDataObjectsList()) {
        System.out.println("Created data object: " + dataObject.getName());
      }
    }
  }
}
// [END vectorsearch_v1_dataobjectservice_dataobjects_batchcreate]