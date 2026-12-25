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

// [START biglake_v1_hivemetastoreservice_hivetable_delete]
import com.google.cloud.biglake.hive.v1.HiveMetastoreServiceClient;
import java.io.IOException;

public class DeleteHiveTable {

  public static void main(String[] args) throws IOException {
    String catalogId = "example-catalog-id";
    String databaseId = "example-database-id";
    String tableId = "example-table-id";
    String projectId = "example-project-id";
    deleteHiveTable(catalogId, databaseId, tableId, projectId);
  }

  /** Deletes a Hive table from a BigLake Hive catalog database. */
  public static void deleteHiveTable(
      String catalogId, String databaseId, String tableId, String projectId) throws IOException {
    try (HiveMetastoreServiceClient client = HiveMetastoreServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/catalogs/%s/databases/%s/tables/%s",
              projectId, catalogId, databaseId, tableId);
      client.deleteHiveTable(name);
      System.out.println("Deleted Hive table: " + name);
    }
  }
}
// [END biglake_v1_hivemetastoreservice_hivetable_delete]