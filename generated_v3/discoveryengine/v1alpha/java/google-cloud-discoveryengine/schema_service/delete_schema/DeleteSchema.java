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

// [START discoveryengine_v1alpha_schemaservice_schema_delete]
import com.google.cloud.discoveryengine.v1alpha.DeleteSchemaRequest;
import com.google.cloud.discoveryengine.v1alpha.SchemaName;
import com.google.cloud.discoveryengine.v1alpha.SchemaServiceClient;
import com.google.longrunning.Operation;

public class DeleteSchema {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataStoreId = "example-data-store-id";
    String schemaId = "example-schema-id";
    deleteSchema(projectId, locationId, dataStoreId, schemaId);
  }

  public static void deleteSchema(
      String projectId, String locationId, String dataStoreId, String schemaId) throws Exception {
    try (SchemaServiceClient client = SchemaServiceClient.create()) {
      String name =
          SchemaName.ofProjectLocationDataStoreSchemaName(
                  projectId, locationId, dataStoreId, schemaId)
              .toString();

      DeleteSchemaRequest request = DeleteSchemaRequest.newBuilder().setName(name).build();

      // DeleteSchema is a long-running operation. Wait for completion.
      Operation operation = client.deleteSchemaCallable().call(request);
      while (!operation.getDone()) {
        Thread.sleep(3000);
        operation = client.getOperationsClient().getOperation(operation.getName());
      }
      if (operation.hasError()) {
        throw new RuntimeException(
            "DeleteSchema operation failed: " + operation.getError().getMessage());
      }
      System.out.printf("Deleted schema: %s%n", name);
    }
  }
}
// [END discoveryengine_v1alpha_schemaservice_schema_delete]