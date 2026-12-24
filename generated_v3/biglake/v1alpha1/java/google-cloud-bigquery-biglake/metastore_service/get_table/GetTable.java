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

package com.google.cloud.bigquery.biglake.v1alpha1;

// [START biglake_v1alpha1_metastoreservice_table_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.bigquery.biglake.v1alpha1.MetastoreServiceClient;
import com.google.cloud.bigquery.biglake.v1alpha1.Table;
import com.google.cloud.bigquery.biglake.v1alpha1.TableName;
import java.io.IOException;

public class GetTable {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String databaseId = "example-database_id";
    String tableId = "example-table_id";
    String projectId = "example-project_id";
    getTable(locationId, catalogId, databaseId, tableId, projectId);
  }

  public static void getTable(
      String locationId, String catalogId, String databaseId, String tableId, String projectId)
      throws Exception {
    try (MetastoreServiceClient client = MetastoreServiceClient.create()) {
      String name =
          TableName.of(projectId, locationId, catalogId, databaseId, tableId).toString();

      Table table = client.getTable(name);
      System.out.println("Retrieved table: " + table.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetTable request failed for table "
              + tableId
              + " in database "
              + databaseId
              + ", catalog "
              + catalogId
              + ", location "
              + locationId
              + ", and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create client: " + e.getMessage());
    }
  }
}
// [END biglake_v1alpha1_metastoreservice_table_get]