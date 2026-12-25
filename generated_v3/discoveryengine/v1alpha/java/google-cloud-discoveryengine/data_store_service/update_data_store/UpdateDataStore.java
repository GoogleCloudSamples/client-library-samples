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

package com.google.cloud.discoveryengine.v1alpha;

// [START discoveryengine_v1alpha_datastoreservice_datastore_update]
import com.google.cloud.discoveryengine.v1alpha.DataStore;
import com.google.cloud.discoveryengine.v1alpha.DataStoreServiceClient;
import com.google.cloud.discoveryengine.v1alpha.DataStoreServiceSettings;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateDataStore {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String dataStoreId = "example-data-store-id";
    updateDataStore(projectId, locationId, dataStoreId);
  }

  public static void updateDataStore(String projectId, String locationId, String dataStoreId)
      throws Exception {
    DataStoreServiceSettings.Builder settingsBuilder =
        DataStoreServiceSettings.newHttpJsonBuilder();
    if (!"global".equals(locationId)) {
      settingsBuilder.setEndpoint(String.format("%s-discoveryengine.googleapis.com:443", locationId));
    }

    try (DataStoreServiceClient client = DataStoreServiceClient.create(settingsBuilder.build())) {
      DataStore dataStore =
          DataStore.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/collections/default_collection/dataStores/%s",
                      projectId, locationId, dataStoreId))
              .setDisplayName("Updated Data Store")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      DataStore response = client.updateDataStore(dataStore, updateMask);
      System.out.println("Updated data store: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    }
  }
}
// [END discoveryengine_v1alpha_datastoreservice_datastore_update]