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

package com.google.cloud.biglake.v1;

// [START biglake_v1_hivemetastoreservice_hivetable_update]
import com.google.cloud.biglake.hive.v1.HiveMetastoreServiceClient;
import com.google.cloud.biglake.hive.v1.HiveTable;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateHiveTable {

  public static void main(String[] args) throws IOException {
    String tableId = "example-table-id";
    String catalogId = "example-catalog-id";
    String databaseId = "example-database-id";
    String projectId = "example-project-id";
    updateHiveTable(tableId, catalogId, databaseId, projectId);
  }

  /** Updates the description of an existing BigLake Hive table. */
  public static void updateHiveTable(
      String tableId, String catalogId, String databaseId, String projectId) throws IOException {
    // Initialize client with try-with-resources to close it after use.
    try (HiveMetastoreServiceClient client = HiveMetastoreServiceClient.create()) {
      String tableName =
          String.format(
              "projects/%s/catalogs/%s/databases/%s/tables/%s",
              projectId, catalogId, databaseId, tableId);

      HiveTable hiveTable =
          HiveTable.newBuilder()
              .setName(tableName)
              .setDescription("Updated table description")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      HiveTable response = client.updateHiveTable(hiveTable, updateMask);
      System.out.println("Updated Hive table: " + response.getName());
      System.out.println("Create time: " + response.getCreateTime());
      System.out.println("Description: " + response.getDescription());
      System.out.println("Table type: " + response.getTableType());
    }
  }
}
// [END biglake_v1_hivemetastoreservice_hivetable_update]