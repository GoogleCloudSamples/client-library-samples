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

// [START discoveryengine_v1alpha_schemaservice_schema_create]
import com.google.cloud.discoveryengine.v1alpha.CreateSchemaRequest;
import com.google.cloud.discoveryengine.v1alpha.Schema;
import com.google.cloud.discoveryengine.v1alpha.SchemaServiceClient;
import java.util.concurrent.TimeUnit;

public class CreateSchema {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String dataStoreId = "example-data-store-id";
    String schemaId = "example-schema-id";
    createSchema(projectId, locationId, dataStoreId, schemaId);
  }

  public static void createSchema(
      String projectId, String locationId, String dataStoreId, String schemaId) throws Exception {
    try (SchemaServiceClient client = SchemaServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s", projectId, locationId, dataStoreId);

      Schema schema =
          Schema.newBuilder()
              .setJsonSchema(
                  "{\"$schema\":\"https://json-schema.org/draft/2020-12/schema\",\"type\":\"object\",\"properties\":{\"title\":{\"type\":\"string\"}}}")
              .build();

      CreateSchemaRequest request =
          CreateSchemaRequest.newBuilder()
              .setParent(parent)
              .setSchema(schema)
              .setSchemaId(schemaId)
              .build();

      // Schema creation is a long-running operation.
      Schema response = client.createSchemaAsync(request).get(5, TimeUnit.MINUTES);
      System.out.println("Created schema: " + response.getName());
    }
  }
}
// [END discoveryengine_v1alpha_schemaservice_schema_create]