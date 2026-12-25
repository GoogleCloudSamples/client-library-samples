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

// [START biglake_v1_metastoreservice_database_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.bigquery.biglake.v1.Database;
import com.google.cloud.bigquery.biglake.v1.DatabaseName;
import com.google.cloud.bigquery.biglake.v1.MetastoreServiceClient;
import java.io.IOException;

public class DeleteDatabase {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location-id";
    String projectId = "example-project-id";
    String catalogId = "example-catalog-id";
    String databaseId = "example-database-id";
    deleteDatabase(locationId, projectId, catalogId, databaseId);
  }

  public static void deleteDatabase(
      String locationId, String projectId, String catalogId, String databaseId) throws Exception {
    try (MetastoreServiceClient client = MetastoreServiceClient.create()) {
      String name = DatabaseName.of(projectId, locationId, catalogId, databaseId).toString();
      Database database = client.deleteDatabase(name);
      System.out.println("Deleted database: " + database.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the database exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteDatabase request failed for database "
              + databaseId
              + " in catalog "
              + catalogId
              + ", project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to initialize MetastoreServiceClient: " + e.getMessage());
    }
  }
}
// [END biglake_v1_metastoreservice_database_delete]