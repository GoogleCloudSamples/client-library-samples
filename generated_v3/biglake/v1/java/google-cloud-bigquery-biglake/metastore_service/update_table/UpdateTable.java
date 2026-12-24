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

package com.google.cloud.bigquery.biglake.v1;

// [START biglake_v1_metastoreservice_table_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.bigquery.biglake.v1.HiveTableOptions;
import com.google.cloud.bigquery.biglake.v1.MetastoreServiceClient;
import com.google.cloud.bigquery.biglake.v1.Table;
import com.google.cloud.bigquery.biglake.v1.TableName;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateTable {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String databaseId = "example-database_id";
    String tableId = "example-table_id";
    String projectId = "example-project_id";
    updateTable(locationId, catalogId, databaseId, tableId, projectId);
  }

  public static void updateTable(
      String locationId, String catalogId, String databaseId, String tableId, String projectId)
      throws Exception {
    try (MetastoreServiceClient client = MetastoreServiceClient.create()) {
      Table table =
          Table.newBuilder()
              .setName(
                  TableName.of(projectId, locationId, catalogId, databaseId, tableId).toString())
              .setHiveOptions(
                  HiveTableOptions.newBuilder()
                      .putParameters("owner", "data_engineering")
                      .build())
              .build();

      FieldMask updateMask =
          FieldMask.newBuilder().addPaths("hive_options.parameters").build();

      Table updatedTable = client.updateTable(table, updateMask);
      System.out.println("Updated table: " + updatedTable.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateTable request failed for table "
              + tableId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create MetastoreServiceClient: " + e.getMessage());
    }
  }
}
// [END biglake_v1_metastoreservice_table_update]