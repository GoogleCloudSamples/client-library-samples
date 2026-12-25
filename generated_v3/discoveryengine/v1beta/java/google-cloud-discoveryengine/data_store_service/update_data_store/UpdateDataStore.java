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

package com.google.cloud.discoveryengine.v1beta;

// [START discoveryengine_v1beta_datastoreservice_datastore_update]
import com.google.cloud.discoveryengine.v1beta.DataStore;
import com.google.cloud.discoveryengine.v1beta.DataStoreName;
import com.google.cloud.discoveryengine.v1beta.DataStoreServiceClient;
import com.google.protobuf.FieldMask;

public class UpdateDataStore {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String dataStoreId = "example-data-store-id";
    updateDataStore(projectId, locationId, dataStoreId);
  }

  public static void updateDataStore(String projectId, String locationId, String dataStoreId)
      throws Exception {
    try (DataStoreServiceClient client = DataStoreServiceClient.create()) {
      DataStore dataStore =
          DataStore.newBuilder()
              .setName(
                  DataStoreName.ofProjectLocationCollectionDataStoreName(
                          projectId, locationId, "default_collection", dataStoreId)
                      .toString())
              .setDisplayName("Updated Data Store")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      DataStore response = client.updateDataStore(dataStore, updateMask);

      System.out.println("Updated Data Store: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
    }
  }
}
// [END discoveryengine_v1beta_datastoreservice_datastore_update]