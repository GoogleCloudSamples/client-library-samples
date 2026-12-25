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

// [START biglake_v1alpha1_metastoreservice_database_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.bigquery.biglake.v1alpha1.Database;
import com.google.cloud.bigquery.biglake.v1alpha1.MetastoreServiceClient;
import java.io.IOException;

public class CreateDatabase {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String databaseId = "example-database_id";
    String projectId = "example-project_id";
    createDatabase(locationId, catalogId, databaseId, projectId);
  }

  public static void createDatabase(
      String locationId, String catalogId, String databaseId, String projectId) throws Exception {
    try (MetastoreServiceClient client = MetastoreServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/catalogs/%s", projectId, locationId, catalogId);
      Database database = Database.newBuilder().setType(Database.Type.HIVE).build();

      Database response = client.createDatabase(parent, database, databaseId);
      System.out.println("Created database: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println("Error: Verify that the database ID is unique: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateDatabase request failed for database "
              + databaseId
              + " in catalog "
              + catalogId
              + " in project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END biglake_v1alpha1_metastoreservice_database_create]