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

// [START discoveryengine_v1alpha_datastoreservice_documentprocessingconfig_get]
import com.google.cloud.discoveryengine.v1alpha.DataStoreServiceClient;
import com.google.cloud.discoveryengine.v1alpha.DocumentProcessingConfig;
import com.google.cloud.discoveryengine.v1alpha.GetDocumentProcessingConfigRequest;

public class GetDocumentProcessingConfig {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    String projectId = "example-project_id";
    getDocumentProcessingConfig(locationId, dataStoreId, projectId);
  }

  public static void getDocumentProcessingConfig(
      String locationId, String dataStoreId, String projectId) throws Exception {
    try (DataStoreServiceClient client = DataStoreServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/collections/default_collection/dataStores/%s/documentProcessingConfig",
              projectId, locationId, dataStoreId);

      GetDocumentProcessingConfigRequest request =
          GetDocumentProcessingConfigRequest.newBuilder().setName(name).build();

      DocumentProcessingConfig response = client.getDocumentProcessingConfig(request);
      System.out.println("Document processing config name: " + response.getName());
    }
  }
}
// [END discoveryengine_v1alpha_datastoreservice_documentprocessingconfig_get]