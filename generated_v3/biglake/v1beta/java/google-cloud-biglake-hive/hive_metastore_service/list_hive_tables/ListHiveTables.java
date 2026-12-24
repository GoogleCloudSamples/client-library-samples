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

// [START biglake_v1beta_hivemetastoreservice_hivetables_list]
import com.google.cloud.biglake.hive.v1beta.HiveMetastoreServiceClient;
import com.google.cloud.biglake.hive.v1beta.HiveTable;
import java.io.IOException;

public class ListHiveTables {

  public static void main(String[] args) throws IOException {
    String catalogId = "example-catalog-id";
    String databaseId = "example-database-id";
    String projectId = "example-project-id";
    listHiveTables(catalogId, databaseId, projectId);
  }

  /** Lists all Hive tables in the specified BigLake catalog and database. */
  public static void listHiveTables(String catalogId, String databaseId, String projectId)
      throws IOException {
    // Initialize a client that sends requests. Create the client once and reuse it across requests.
    try (HiveMetastoreServiceClient client = HiveMetastoreServiceClient.create()) {
      String parent =
          String.format("projects/%s/catalogs/%s/databases/%s", projectId, catalogId, databaseId);

      for (HiveTable table : client.listHiveTables(parent).iterateAll()) {
        System.out.println("Hive table: " + table.getName());
      }
    }
  }
}
// [END biglake_v1beta_hivemetastoreservice_hivetables_list]