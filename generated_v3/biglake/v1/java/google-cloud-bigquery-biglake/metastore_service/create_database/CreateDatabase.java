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

// [START biglake_v1_metastoreservice_database_create]
import com.google.cloud.bigquery.biglake.v1.CatalogName;
import com.google.cloud.bigquery.biglake.v1.Database;
import com.google.cloud.bigquery.biglake.v1.HiveDatabaseOptions;
import com.google.cloud.bigquery.biglake.v1.MetastoreServiceClient;
import java.io.IOException;

public class CreateDatabase {

  public static void main(String[] args) throws IOException {
    String locationId = "example-location-id";
    String catalogId = "example-catalog-id";
    String databaseId = "example-database-id";
    String projectId = "example-project-id";
    createDatabase(locationId, catalogId, databaseId, projectId);
  }

  public static void createDatabase(
      String locationId, String catalogId, String databaseId, String projectId)
      throws IOException {
    try (MetastoreServiceClient client = MetastoreServiceClient.create()) {
      String parent = CatalogName.of(projectId, locationId, catalogId).toString();
      Database database =
          Database.newBuilder()
              .setType(Database.Type.HIVE)
              .setHiveOptions(
                  HiveDatabaseOptions.newBuilder()
                      .setLocationUri("gs://example-bucket/hive-warehouse")
                      .build())
              .build();

      Database response = client.createDatabase(parent, database, databaseId);
      System.out.println("Created database: " + response.getName());
    }
  }
}
// [END biglake_v1_metastoreservice_database_create]