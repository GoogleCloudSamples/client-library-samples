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

// [START discoveryengine_v1_schemaservice_schema_get]
import com.google.cloud.discoveryengine.v1.Schema;
import com.google.cloud.discoveryengine.v1.SchemaName;
import com.google.cloud.discoveryengine.v1.SchemaServiceClient;

public class GetSchema {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    String schemaId = "example-schema_id";
    getSchema(projectId, locationId, dataStoreId, schemaId);
  }

  public static void getSchema(
      String projectId, String locationId, String dataStoreId, String schemaId) throws Exception {
    try (SchemaServiceClient client = SchemaServiceClient.create()) {
      String name =
          SchemaName.ofProjectLocationDataStoreSchemaName(
                  projectId, locationId, dataStoreId, schemaId)
              .toString();

      Schema response = client.getSchema(name);
      System.out.println("Retrieved schema: " + response.getName());
      System.out.println("Schema JSON: " + response.getJsonSchema());
    }
  }
}
// [END discoveryengine_v1_schemaservice_schema_get]