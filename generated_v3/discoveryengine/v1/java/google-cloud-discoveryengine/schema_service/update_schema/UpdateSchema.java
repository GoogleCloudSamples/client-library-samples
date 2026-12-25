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

// [START discoveryengine_v1_schemaservice_schema_update]
import com.google.cloud.discoveryengine.v1.Schema;
import com.google.cloud.discoveryengine.v1.SchemaName;
import com.google.cloud.discoveryengine.v1.SchemaServiceClient;
import com.google.cloud.discoveryengine.v1.SchemaServiceSettings;
import com.google.cloud.discoveryengine.v1.UpdateSchemaRequest;

public class UpdateSchema {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String dataStoreId = "example-data-store-id";
    String schemaId = "example-schema-id";
    updateSchema(projectId, locationId, dataStoreId, schemaId);
  }

  public static void updateSchema(
      String projectId, String locationId, String dataStoreId, String schemaId) throws Exception {
    SchemaServiceSettings.Builder settingsBuilder = SchemaServiceSettings.newBuilder();
    if (!"global".equals(locationId)) {
      settingsBuilder.setEndpoint(
          String.format("%s-discoveryengine.googleapis.com:443", locationId));
    }

    try (SchemaServiceClient client = SchemaServiceClient.create(settingsBuilder.build())) {
      SchemaName schemaName = SchemaName.of(projectId, locationId, dataStoreId, schemaId);

      // Follow Get-then-Update flow as required for full-replacement update.
      Schema existingSchema = client.getSchema(schemaName);

      // Define updated JSON schema structure.
      String jsonSchema =
          "{\"$schema\":\"https://json-schema.org/draft/2020-12/schema\",\"type\":\"object\"}";

      Schema schema =
          existingSchema.toBuilder()
              .setName(schemaName.toString())
              .setJsonSchema(jsonSchema)
              .build();

      UpdateSchemaRequest request =
          UpdateSchemaRequest.newBuilder()
              .setSchema(schema)
              .build();

      // Wait for the long-running operation to complete.
      Schema response = client.updateSchemaAsync(request).get();
      System.out.println("Updated schema: " + response.getName());
    }
  }
}
// [END discoveryengine_v1_schemaservice_schema_update]