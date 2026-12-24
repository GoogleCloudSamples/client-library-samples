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

// [START biglake_v1beta_hivemetastoreservice_hivedatabase_get]
import com.google.cloud.biglake.hive.v1beta.HiveDatabase;
import com.google.cloud.biglake.hive.v1beta.HiveMetastoreServiceClient;
import java.io.IOException;

public class GetHiveDatabase {

  public static void main(String[] args) throws IOException {
    String catalogId = "example-catalog-id";
    String databaseId = "example-database-id";
    String projectId = "example-project-id";
    getHiveDatabase(catalogId, databaseId, projectId);
  }

  public static void getHiveDatabase(String catalogId, String databaseId, String projectId)
      throws IOException {
    // Initialize the client for sending requests. The client can be reused for multiple requests.
    try (HiveMetastoreServiceClient client = HiveMetastoreServiceClient.create()) {
      String name =
          String.format("projects/%s/catalogs/%s/databases/%s", projectId, catalogId, databaseId);

      HiveDatabase response = client.getHiveDatabase(name);
      System.out.println("Retrieved Hive database: " + response.getName());
    }
  }
}
// [END biglake_v1beta_hivemetastoreservice_hivedatabase_get]