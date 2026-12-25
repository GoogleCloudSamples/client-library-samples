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

// [START discoveryengine_v1beta_schemaservice_schemas_list]
import com.google.cloud.discoveryengine.v1beta.DataStoreName;
import com.google.cloud.discoveryengine.v1beta.ListSchemasRequest;
import com.google.cloud.discoveryengine.v1beta.Schema;
import com.google.cloud.discoveryengine.v1beta.SchemaServiceClient;
import com.google.cloud.discoveryengine.v1beta.SchemaServiceSettings;

public class ListSchemas {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String dataStoreId = "example-data-store-id";
    listSchemas(projectId, locationId, dataStoreId);
  }

  /** Lists schemas in a Discovery Engine data store. */
  public static void listSchemas(String projectId, String locationId, String dataStoreId)
      throws Exception {
    SchemaServiceSettings.Builder settingsBuilder = SchemaServiceSettings.newBuilder();
    if (!"global".equals(locationId)) {
      settingsBuilder.setEndpoint(locationId + "-discoveryengine.googleapis.com:443");
    }

    try (SchemaServiceClient client = SchemaServiceClient.create(settingsBuilder.build())) {
      String parent =
          DataStoreName.ofProjectLocationDataStoreName(projectId, locationId, dataStoreId)
              .toString();

      ListSchemasRequest request = ListSchemasRequest.newBuilder().setParent(parent).build();

      boolean found = false;
      for (Schema schema : client.listSchemas(request).iterateAll()) {
        System.out.println("Schema: " + schema.getName());
        found = true;
      }
      if (!found) {
        System.out.println("No schemas found.");
      }
    }
  }
}
// [END discoveryengine_v1beta_schemaservice_schemas_list]