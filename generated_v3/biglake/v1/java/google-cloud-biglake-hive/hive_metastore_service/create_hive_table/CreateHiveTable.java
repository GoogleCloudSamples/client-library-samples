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

// [START biglake_v1_hivemetastoreservice_hivetable_create]
import com.google.cloud.biglake.hive.v1.FieldSchema;
import com.google.cloud.biglake.hive.v1.HiveMetastoreServiceClient;
import com.google.cloud.biglake.hive.v1.HiveTable;
import com.google.cloud.biglake.hive.v1.StorageDescriptor;
import java.io.IOException;

public class CreateHiveTable {

  public static void main(String[] args) throws IOException {
    String catalogId = "example-catalog-id";
    String databaseId = "example-database-id";
    String hiveTableId = "example-hive-table-id";
    String projectId = "example-project-id";
    createHiveTable(catalogId, databaseId, hiveTableId, projectId);
  }

  public static void createHiveTable(
      String catalogId, String databaseId, String hiveTableId, String projectId)
      throws IOException {
    // Initialize client that sends requests. The client can be reused for multiple requests.
    try (HiveMetastoreServiceClient client = HiveMetastoreServiceClient.create()) {
      String parent =
          String.format("projects/%s/catalogs/%s/databases/%s", projectId, catalogId, databaseId);

      FieldSchema column =
          FieldSchema.newBuilder()
              .setName("id")
              .setType("STRING")
              .build();

      StorageDescriptor storageDescriptor =
          StorageDescriptor.newBuilder()
              .addColumns(column)
              .build();

      HiveTable hiveTable =
          HiveTable.newBuilder()
              .setStorageDescriptor(storageDescriptor)
              .build();

      HiveTable response = client.createHiveTable(parent, hiveTable, hiveTableId);
      System.out.println("Created Hive table: " + response.getName());
    }
  }
}
// [END biglake_v1_hivemetastoreservice_hivetable_create]