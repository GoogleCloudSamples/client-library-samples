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

// [START discoveryengine_v1beta_schemaservice_schema_update]
import com.google.cloud.discoveryengine.v1beta.Schema;
import com.google.cloud.discoveryengine.v1beta.SchemaName;
import com.google.cloud.discoveryengine.v1beta.SchemaServiceClient;
import com.google.cloud.discoveryengine.v1beta.UpdateSchemaRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateSchema {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    String schemaId = "example-schema_id";
    updateSchema(projectId, locationId, dataStoreId, schemaId);
  }

  public static void updateSchema(
      String projectId, String locationId, String dataStoreId, String schemaId) throws Exception {
    try (SchemaServiceClient client = SchemaServiceClient.create()) {
      // Defines the updated JSON schema structure to perform a full replacement
      String jsonSchema =
          "{\"$schema\":\"https://json-schema.org/draft/2020-12/schema\","
              + "\"type\":\"object\","
              + "\"properties\":{\"title\":{\"type\":\"string\"}}}";

      Schema schema =
          Schema.newBuilder()
              .setName(
                  SchemaName.ofProjectLocationDataStoreSchemaName(
                          projectId, locationId, dataStoreId, schemaId)
                      .toString())
              .setJsonSchema(jsonSchema)
              .build();

      UpdateSchemaRequest request =
          UpdateSchemaRequest.newBuilder()
              .setSchema(schema)
              .build();

      // Long-running operation; block until completion
      Schema response = client.updateSchemaAsync(request).get(5, TimeUnit.MINUTES);
      System.out.println("Updated schema: " + response.getName());
    }
  }
}
// [END discoveryengine_v1beta_schemaservice_schema_update]