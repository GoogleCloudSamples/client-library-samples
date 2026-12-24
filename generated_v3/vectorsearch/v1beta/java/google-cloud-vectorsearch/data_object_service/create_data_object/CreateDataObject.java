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

// [START vectorsearch_v1beta_dataobjectservice_dataobject_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.vectorsearch.v1beta.CreateDataObjectRequest;
import com.google.cloud.vectorsearch.v1beta.DataObject;
import com.google.cloud.vectorsearch.v1beta.DataObjectServiceClient;
import com.google.cloud.vectorsearch.v1beta.DenseVector;
import com.google.cloud.vectorsearch.v1beta.Vector;
import com.google.protobuf.Struct;
import com.google.protobuf.Value;
import java.io.IOException;

public class CreateDataObject {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String collectionId = "example-collection_id";
    String dataObjectId = "example-data_object_id";
    createDataObject(projectId, locationId, collectionId, dataObjectId);
  }

  public static void createDataObject(
      String projectId, String locationId, String collectionId, String dataObjectId)
      throws Exception {
    try (DataObjectServiceClient client = DataObjectServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/collections/%s", projectId, locationId, collectionId);

      DenseVector denseVector =
          DenseVector.newBuilder()
              .addValues(0.1f)
              .addValues(0.2f)
              .addValues(0.3f)
              .build();
      Vector vector = Vector.newBuilder().setDense(denseVector).build();
      Struct metadata =
          Struct.newBuilder()
              .putFields("title", Value.newBuilder().setStringValue("Sample Data Object").build())
              .build();

      DataObject dataObject =
          DataObject.newBuilder()
              .putVectors("default", vector)
              .setData(metadata)
              .build();

      CreateDataObjectRequest request =
          CreateDataObjectRequest.newBuilder()
              .setParent(parent)
              .setDataObjectId(dataObjectId)
              .setDataObject(dataObject)
              .build();

      DataObject response = client.createDataObject(request);
      System.out.println("Created DataObject: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println("Error: Verify that the data object ID is unique: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateDataObject request failed for data object "
              + dataObjectId
              + " in collection "
              + collectionId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create DataObjectServiceClient: " + e.getMessage());
    }
  }
}
// [END vectorsearch_v1beta_dataobjectservice_dataobject_create]