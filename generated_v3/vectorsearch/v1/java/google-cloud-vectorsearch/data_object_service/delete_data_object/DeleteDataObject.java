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

// [START vectorsearch_v1_dataobjectservice_dataobject_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.vectorsearch.v1.DataObjectServiceClient;

public class DeleteDataObject {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String collectionId = "example-collection_id";
    String dataObjectId = "example-data_object_id";
    deleteDataObject(projectId, locationId, collectionId, dataObjectId);
  }

  public static void deleteDataObject(
      String projectId, String locationId, String collectionId, String dataObjectId)
      throws Exception {
    try (DataObjectServiceClient client = DataObjectServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/collections/%s/dataObjects/%s",
              projectId, locationId, collectionId, dataObjectId);

      client.deleteDataObject(name);
      System.out.println("Deleted data object: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteDataObject request failed for data object %s in collection %s, location %s, project %s: %s",
              dataObjectId, collectionId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END vectorsearch_v1_dataobjectservice_dataobject_delete]