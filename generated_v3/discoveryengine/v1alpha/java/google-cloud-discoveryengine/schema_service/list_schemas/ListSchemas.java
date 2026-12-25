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

// [START discoveryengine_v1alpha_schemaservice_schemas_list]
import com.google.cloud.discoveryengine.v1alpha.ListSchemasRequest;
import com.google.cloud.discoveryengine.v1alpha.Schema;
import com.google.cloud.discoveryengine.v1alpha.SchemaServiceClient;
import java.io.IOException;

public class ListSchemas {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataStoreId = "example-data-store-id";
    listSchemas(projectId, locationId, dataStoreId);
  }

  public static void listSchemas(String projectId, String locationId, String dataStoreId)
      throws IOException {
    try (SchemaServiceClient client = SchemaServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s", projectId, locationId, dataStoreId);
      ListSchemasRequest request = ListSchemasRequest.newBuilder().setParent(parent).build();

      for (Schema schema : client.listSchemas(request).iterateAll()) {
        System.out.println("Schema: " + schema.getName());
      }
    }
  }
}
// [END discoveryengine_v1alpha_schemaservice_schemas_list]