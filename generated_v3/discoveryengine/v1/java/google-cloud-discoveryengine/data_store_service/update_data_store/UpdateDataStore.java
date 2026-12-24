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

package com.google.cloud.discoveryengine.v1;

// [START discoveryengine_v1_datastoreservice_datastore_update]
import com.google.cloud.discoveryengine.v1.DataStore;
import com.google.cloud.discoveryengine.v1.DataStoreName;
import com.google.cloud.discoveryengine.v1.DataStoreServiceClient;
import com.google.cloud.discoveryengine.v1.UpdateDataStoreRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateDataStore {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    updateDataStore(projectId, locationId, dataStoreId);
  }

  public static void updateDataStore(String projectId, String locationId, String dataStoreId)
      throws IOException {
    try (DataStoreServiceClient client = DataStoreServiceClient.create()) {
      DataStore dataStore =
          DataStore.newBuilder()
              .setName(
                  DataStoreName.ofProjectLocationCollectionDataStoreName(
                          projectId, locationId, "default_collection", dataStoreId)
                      .toString())
              .setDisplayName("Updated Data Store Display Name")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      UpdateDataStoreRequest request =
          UpdateDataStoreRequest.newBuilder()
              .setDataStore(dataStore)
              .setUpdateMask(updateMask)
              .build();

      DataStore response = client.updateDataStore(request);

      System.out.println("Updated data store: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    }
  }
}
// [END discoveryengine_v1_datastoreservice_datastore_update]