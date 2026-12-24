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

// [START discoveryengine_v1alpha_datastoreservice_datastores_list]
import com.google.cloud.discoveryengine.v1alpha.CollectionName;
import com.google.cloud.discoveryengine.v1alpha.DataStore;
import com.google.cloud.discoveryengine.v1alpha.DataStoreServiceClient;
import com.google.cloud.discoveryengine.v1alpha.ListDataStoresRequest;

public class ListDataStores {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String collectionId = "default_collection";
    listDataStores(projectId, locationId, collectionId);
  }

  public static void listDataStores(String projectId, String locationId, String collectionId)
      throws Exception {
    try (DataStoreServiceClient client = DataStoreServiceClient.create()) {
      String parent = CollectionName.of(projectId, locationId, collectionId).toString();

      ListDataStoresRequest request =
          ListDataStoresRequest.newBuilder()
              .setParent(parent)
              .build();

      for (DataStore dataStore : client.listDataStores(request).iterateAll()) {
        System.out.println("Data store name: " + dataStore.getName());
        System.out.println("Data store display name: " + dataStore.getDisplayName());
      }
    }
  }
}
// [END discoveryengine_v1alpha_datastoreservice_datastores_list]