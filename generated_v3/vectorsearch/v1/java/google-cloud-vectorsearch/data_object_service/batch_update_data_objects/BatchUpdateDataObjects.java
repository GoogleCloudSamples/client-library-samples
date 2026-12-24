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

// [START vectorsearch_v1_dataobjectservice_dataobjects_batchupdate]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.vectorsearch.v1.BatchUpdateDataObjectsResponse;
import com.google.cloud.vectorsearch.v1.DataObject;
import com.google.cloud.vectorsearch.v1.DataObjectServiceClient;
import com.google.cloud.vectorsearch.v1.UpdateDataObjectRequest;
import com.google.protobuf.FieldMask;
import com.google.protobuf.Struct;
import com.google.protobuf.Value;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class BatchUpdateDataObjects {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String collectionId = "example-collection-id";
    String dataObjectId = "example-data-object-id";
    batchUpdateDataObjects(projectId, locationId, collectionId, dataObjectId);
  }

  public static void batchUpdateDataObjects(
      String projectId, String locationId, String collectionId, String dataObjectId)
      throws IOException {
    // Initialize the client using Application Default Credentials (ADC).
    try (DataObjectServiceClient client = DataObjectServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/collections/%s", projectId, locationId, collectionId);

      DataObject dataObject =
          DataObject.newBuilder()
              .setName(String.format("%s/dataObjects/%s", parent, dataObjectId))
              .setData(
                  Struct.newBuilder()
                      .putFields(
                          "status", Value.newBuilder().setStringValue("updated").build())
                      .build())
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("data").build();

      UpdateDataObjectRequest updateDataObjectRequest =
          UpdateDataObjectRequest.newBuilder()
              .setDataObject(dataObject)
              .setUpdateMask(updateMask)
              .build();

      List<UpdateDataObjectRequest> requests =
          Collections.singletonList(updateDataObjectRequest);

      BatchUpdateDataObjectsResponse response =
          client.batchUpdateDataObjects(parent, requests);

      System.out.println("Batch updated data objects successfully.");
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: BatchUpdateDataObjects request failed for collection %s in project %s (location: %s): %s",
              collectionId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END vectorsearch_v1_dataobjectservice_dataobjects_batchupdate]