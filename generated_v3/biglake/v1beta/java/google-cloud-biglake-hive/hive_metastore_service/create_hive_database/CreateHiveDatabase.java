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

package com.google.cloud.biglake.v1beta;

// [START biglake_v1beta_hivemetastoreservice_hivedatabase_create]
import com.google.cloud.biglake.hive.v1beta.CreateHiveDatabaseRequest;
import com.google.cloud.biglake.hive.v1beta.HiveDatabase;
import com.google.cloud.biglake.hive.v1beta.HiveMetastoreServiceClient;
import java.io.IOException;

public class CreateHiveDatabase {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String hiveDatabaseId = "example-hive-database-id";
    String catalogId = "example-catalog-id";
    createHiveDatabase(projectId, hiveDatabaseId, catalogId);
  }

  /** Creates a Hive database in the specified BigLake catalog. */
  public static void createHiveDatabase(
      String projectId, String hiveDatabaseId, String catalogId) throws IOException {
    // Initialize client within try-with-resources to ensure automatic cleanup
    try (HiveMetastoreServiceClient client = HiveMetastoreServiceClient.create()) {
      String parent = String.format("projects/%s/catalogs/%s", projectId, catalogId);
      HiveDatabase hiveDatabase =
          HiveDatabase.newBuilder().setDescription("Example Hive database").build();

      CreateHiveDatabaseRequest request =
          CreateHiveDatabaseRequest.newBuilder()
              .setParent(parent)
              .setHiveDatabaseId(hiveDatabaseId)
              .setHiveDatabase(hiveDatabase)
              .build();

      HiveDatabase response = client.createHiveDatabase(request);
      System.out.println("Created Hive database: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    }
  }
}
// [END biglake_v1beta_hivemetastoreservice_hivedatabase_create]