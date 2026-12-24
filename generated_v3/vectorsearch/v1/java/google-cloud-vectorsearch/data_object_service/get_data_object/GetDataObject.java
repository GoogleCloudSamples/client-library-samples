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

// [START vectorsearch_v1_dataobjectservice_dataobject_get]
import com.google.cloud.vectorsearch.v1.DataObject;
import com.google.cloud.vectorsearch.v1.DataObjectServiceClient;
import com.google.cloud.vectorsearch.v1.GetDataObjectRequest;
import java.io.IOException;

public class GetDataObject {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String collectionId = "example-collection-id";
    String dataObjectId = "example-data-object-id";
    getDataObject(projectId, locationId, collectionId, dataObjectId);
  }

  public static void getDataObject(
      String projectId, String locationId, String collectionId, String dataObjectId)
      throws IOException {
    // Initialize client that sends requests. This client only needs to be created
    // once and can be reused for multiple requests.
    try (DataObjectServiceClient client = DataObjectServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/collections/%s/dataObjects/%s",
              projectId, locationId, collectionId, dataObjectId);

      GetDataObjectRequest request = GetDataObjectRequest.newBuilder().setName(name).build();
      DataObject response = client.getDataObject(request);

      System.out.println("Retrieved DataObject name: " + response.getName());
    }
  }
}
// [END vectorsearch_v1_dataobjectservice_dataobject_get]