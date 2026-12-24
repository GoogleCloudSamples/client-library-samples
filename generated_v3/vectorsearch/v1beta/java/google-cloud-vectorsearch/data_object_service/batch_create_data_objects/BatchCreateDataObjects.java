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

// [START vectorsearch_v1beta_dataobjectservice_dataobjects_batchcreate]
import com.google.cloud.vectorsearch.v1beta.BatchCreateDataObjectsRequest;
import com.google.cloud.vectorsearch.v1beta.BatchCreateDataObjectsResponse;
import com.google.cloud.vectorsearch.v1beta.CreateDataObjectRequest;
import com.google.cloud.vectorsearch.v1beta.DataObject;
import com.google.cloud.vectorsearch.v1beta.DataObjectServiceClient;
import com.google.cloud.vectorsearch.v1beta.DenseVector;
import com.google.cloud.vectorsearch.v1beta.Vector;
import com.google.protobuf.Struct;
import com.google.protobuf.Value;
import java.util.Arrays;
import java.util.List;

public class BatchCreateDataObjects {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String collectionId = "example-collection-id";
    batchCreateDataObjects(projectId, locationId, collectionId);
  }

  // Creates data objects in a batch within an existing Collection.
  // Prerequisite: The target Collection must be created prior to executing this method.
  public static void batchCreateDataObjects(
      String projectId, String locationId, String collectionId) throws Exception {
    try (DataObjectServiceClient client = DataObjectServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/collections/%s", projectId, locationId, collectionId);

      DenseVector denseVector1 =
          DenseVector.newBuilder()
              .addValues(0.1f)
              .addValues(0.2f)
              .addValues(0.3f)
              .build();
      Vector vector1 = Vector.newBuilder().setDense(denseVector1).build();
      Struct data1 =
          Struct.newBuilder()
              .putFields(
                  "category",
                  Value.newBuilder().setStringValue("example-category").build())
              .build();

      DataObject dataObject1 =
          DataObject.newBuilder()
              .putVectors("embedding", vector1)
              .setData(data1)
              .build();

      CreateDataObjectRequest request1 =
          CreateDataObjectRequest.newBuilder()
              .setParent(parent)
              .setDataObjectId("example-data-object-1")
              .setDataObject(dataObject1)
              .build();

      DenseVector denseVector2 =
          DenseVector.newBuilder()
              .addValues(0.4f)
              .addValues(0.5f)
              .addValues(0.6f)
              .build();
      Vector vector2 = Vector.newBuilder().setDense(denseVector2).build();
      Struct data2 =
          Struct.newBuilder()
              .putFields(
                  "category",
                  Value.newBuilder().setStringValue("example-category").build())
              .build();

      DataObject dataObject2 =
          DataObject.newBuilder()
              .putVectors("embedding", vector2)
              .setData(data2)
              .build();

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

      System.out.printf(
          "Created %d data objects in collection: %s%n", response.getDataObjectsCount(), parent);
      for (DataObject dataObject : response.getDataObjectsList()) {
        System.out.printf("Created data object: %s%n", dataObject.getName());
      }
    }
  }
}
// [END vectorsearch_v1beta_dataobjectservice_dataobjects_batchcreate]