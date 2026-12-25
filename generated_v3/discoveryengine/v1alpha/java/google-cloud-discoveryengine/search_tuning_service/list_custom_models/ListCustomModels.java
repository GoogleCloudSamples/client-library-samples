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

// [START discoveryengine_v1alpha_searchtuningservice_custommodels_list]
import com.google.cloud.discoveryengine.v1alpha.CustomTuningModel;
import com.google.cloud.discoveryengine.v1alpha.ListCustomModelsRequest;
import com.google.cloud.discoveryengine.v1alpha.ListCustomModelsResponse;
import com.google.cloud.discoveryengine.v1alpha.SearchTuningServiceClient;

public class ListCustomModels {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String collectionId = "default_collection";
    String dataStoreId = "example-data-store-id";
    listCustomModels(projectId, locationId, collectionId, dataStoreId);
  }

  public static void listCustomModels(
      String projectId, String locationId, String collectionId, String dataStoreId)
      throws Exception {
    try (SearchTuningServiceClient client = SearchTuningServiceClient.create()) {
      String dataStore =
          String.format(
              "projects/%s/locations/%s/collections/%s/dataStores/%s",
              projectId, locationId, collectionId, dataStoreId);

      ListCustomModelsRequest request =
          ListCustomModelsRequest.newBuilder().setDataStore(dataStore).build();

      ListCustomModelsResponse response = client.listCustomModels(request);
      System.out.println("Custom models count: " + response.getModelsCount());
      for (CustomTuningModel customModel : response.getModelsList()) {
        System.out.println("Custom model name: " + customModel.getName());
        System.out.println("Display name: " + customModel.getDisplayName());
        System.out.println("Model state: " + customModel.getModelState());
      }
    }
  }
}
// [END discoveryengine_v1alpha_searchtuningservice_custommodels_list]