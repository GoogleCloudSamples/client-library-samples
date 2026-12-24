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

// [START discoveryengine_v1beta_searchtuningservice_custommodels_list]
import com.google.cloud.discoveryengine.v1beta.CustomTuningModel;
import com.google.cloud.discoveryengine.v1beta.DataStoreName;
import com.google.cloud.discoveryengine.v1beta.ListCustomModelsRequest;
import com.google.cloud.discoveryengine.v1beta.ListCustomModelsResponse;
import com.google.cloud.discoveryengine.v1beta.SearchTuningServiceClient;
import java.io.IOException;

public class ListCustomModels {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "global";
    String collectionId = "default_collection";
    String dataStoreId = "example-data-store-id";
    listCustomModels(projectId, locationId, collectionId, dataStoreId);
  }

  /** Lists custom tuning models for a Discovery Engine data store. */
  public static void listCustomModels(
      String projectId, String locationId, String collectionId, String dataStoreId)
      throws IOException {
    try (SearchTuningServiceClient client = SearchTuningServiceClient.create()) {
      String dataStore =
          DataStoreName.ofProjectLocationCollectionDataStoreName(
                  projectId, locationId, collectionId, dataStoreId)
              .toString();

      ListCustomModelsRequest request =
          ListCustomModelsRequest.newBuilder().setDataStore(dataStore).build();

      ListCustomModelsResponse response = client.listCustomModels(request);
      System.out.printf("Custom models count: %d%n", response.getModelsCount());
      for (CustomTuningModel customModel : response.getModelsList()) {
        System.out.printf("Model Name: %s%n", customModel.getName());
        System.out.printf("Display Name: %s%n", customModel.getDisplayName());
        System.out.printf("Model State: %s%n", customModel.getModelState());
      }
    }
  }
}
// [END discoveryengine_v1beta_searchtuningservice_custommodels_list]