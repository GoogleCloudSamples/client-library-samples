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

// [START biglake_v1alpha1_metastoreservice_database_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.bigquery.biglake.v1alpha1.Database;
import com.google.cloud.bigquery.biglake.v1alpha1.DatabaseName;
import com.google.cloud.bigquery.biglake.v1alpha1.MetastoreServiceClient;
import java.io.IOException;

public class DeleteDatabase {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String databaseId = "example-database_id";
    String projectId = "example-project_id";
    deleteDatabase(locationId, catalogId, databaseId, projectId);
  }

  public static void deleteDatabase(
      String locationId, String catalogId, String databaseId, String projectId) throws Exception {
    // Initialize client within try-with-resources to ensure automatic cleanup
    try (MetastoreServiceClient client = MetastoreServiceClient.create()) {
      String name = DatabaseName.of(projectId, locationId, catalogId, databaseId).toString();

      Database response = client.deleteDatabase(name);
      System.out.println("Deleted database: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteDatabase request failed for database %s in catalog %s, project %s,"
                  + " location %s: %s",
              databaseId, catalogId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Client creation failed for database %s in catalog %s, project %s,"
                  + " location %s: %s",
              databaseId, catalogId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END biglake_v1alpha1_metastoreservice_database_delete]