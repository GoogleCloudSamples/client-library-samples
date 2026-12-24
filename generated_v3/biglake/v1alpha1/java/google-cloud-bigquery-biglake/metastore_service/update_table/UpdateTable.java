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

package com.google.cloud.biglake.v1alpha1;

// [START biglake_v1alpha1_metastoreservice_table_update]
import com.google.cloud.bigquery.biglake.v1alpha1.MetastoreServiceClient;
import com.google.cloud.bigquery.biglake.v1alpha1.Table;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateTable {

  public static void main(String[] args) throws IOException {
    String locationId = "example-location-id";
    String catalogId = "example-catalog-id";
    String databaseId = "example-database-id";
    String tableId = "example-table-id";
    String projectId = "example-project-id";
    updateTable(locationId, catalogId, databaseId, tableId, projectId);
  }

  public static void updateTable(
      String locationId, String catalogId, String databaseId, String tableId, String projectId)
      throws IOException {
    try (MetastoreServiceClient client = MetastoreServiceClient.create()) {
      Table table =
          Table.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/catalogs/%s/databases/%s/tables/%s",
                      projectId, locationId, catalogId, databaseId, tableId))
              .setType(Table.Type.HIVE)
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("type").build();

      Table response = client.updateTable(table, updateMask);
      System.out.println("Updated table: " + response.getName());
    }
  }
}
// [END biglake_v1alpha1_metastoreservice_table_update]