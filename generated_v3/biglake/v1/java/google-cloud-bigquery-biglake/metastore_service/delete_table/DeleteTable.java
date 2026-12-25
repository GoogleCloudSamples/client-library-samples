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

// [START biglake_v1_metastoreservice_table_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.bigquery.biglake.v1.MetastoreServiceClient;
import com.google.cloud.bigquery.biglake.v1.Table;
import com.google.cloud.bigquery.biglake.v1.TableName;

public class DeleteTable {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location-id";
    String catalogId = "example-catalog-id";
    String databaseId = "example-database-id";
    String tableId = "example-table-id";
    String projectId = "example-project-id";
    deleteTable(locationId, catalogId, databaseId, tableId, projectId);
  }

  public static void deleteTable(
      String locationId, String catalogId, String databaseId, String tableId, String projectId)
      throws Exception {
    try (MetastoreServiceClient client = MetastoreServiceClient.create()) {
      String name = TableName.of(projectId, locationId, catalogId, databaseId, tableId).toString();

      Table response = client.deleteTable(name);
      System.out.println("Deleted table: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteTable request failed for table "
              + tableId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END biglake_v1_metastoreservice_table_delete]