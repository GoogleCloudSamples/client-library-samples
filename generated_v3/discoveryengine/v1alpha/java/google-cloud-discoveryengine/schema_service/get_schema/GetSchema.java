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

// [START discoveryengine_v1alpha_schemaservice_schema_get]
import com.google.cloud.discoveryengine.v1alpha.GetSchemaRequest;
import com.google.cloud.discoveryengine.v1alpha.Schema;
import com.google.cloud.discoveryengine.v1alpha.SchemaServiceClient;
import java.io.IOException;

public class GetSchema {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    String schemaId = "example-schema_id";
    getSchema(projectId, locationId, dataStoreId, schemaId);
  }

  public static void getSchema(
      String projectId, String locationId, String dataStoreId, String schemaId)
      throws Exception {
    try (SchemaServiceClient client = SchemaServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/dataStores/%s/schemas/%s",
              projectId, locationId, dataStoreId, schemaId);

      GetSchemaRequest request = GetSchemaRequest.newBuilder().setName(name).build();

      Schema schema = client.getSchema(request);

      System.out.println("Schema retrieved: " + schema.getName());
      System.out.println("Schema JSON definition: " + schema.getJsonSchema());
    }
  }
}
// [END discoveryengine_v1alpha_schemaservice_schema_get]