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

// [START biglake_v1_hivemetastoreservice_hivedatabase_delete]
import com.google.cloud.biglake.hive.v1.HiveMetastoreServiceClient;
import java.io.IOException;

public class DeleteHiveDatabase {

  public static void main(String[] args) throws IOException {
    String catalogId = "example-catalog-id";
    String databaseId = "example-database-id";
    String projectId = "example-project-id";
    deleteHiveDatabase(catalogId, databaseId, projectId);
  }

  public static void deleteHiveDatabase(String catalogId, String databaseId, String projectId)
      throws IOException {
    // Initialize client in try-with-resources statement to ensure deterministic resource closure.
    try (HiveMetastoreServiceClient client = HiveMetastoreServiceClient.create()) {
      String name =
          String.format("projects/%s/catalogs/%s/databases/%s", projectId, catalogId, databaseId);
      client.deleteHiveDatabase(name);
      System.out.println("Deleted Hive database: " + name);
    }
  }
}
// [END biglake_v1_hivemetastoreservice_hivedatabase_delete]