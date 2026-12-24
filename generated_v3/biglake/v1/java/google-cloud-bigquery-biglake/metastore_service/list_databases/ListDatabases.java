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

// [START biglake_v1_metastoreservice_databases_list]
import com.google.cloud.bigquery.biglake.v1.CatalogName;
import com.google.cloud.bigquery.biglake.v1.Database;
import com.google.cloud.bigquery.biglake.v1.MetastoreServiceClient;
import java.io.IOException;

public class ListDatabases {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project";
    String locationId = "us-central1";
    String catalogId = "example_catalog";
    listDatabases(projectId, locationId, catalogId);
  }

  /** Lists all BigLake databases in a catalog. */
  public static void listDatabases(String projectId, String locationId, String catalogId)
      throws IOException {
    String parent = CatalogName.of(projectId, locationId, catalogId).toString();

    try (MetastoreServiceClient client = MetastoreServiceClient.create()) {
      for (Database database : client.listDatabases(parent).iterateAll()) {
        System.out.println("Database: " + database.getName());
        if (database.hasCreateTime()) {
          System.out.println("Creation Date: " + database.getCreateTime().getSeconds());
        }
        System.out.println("Type: " + database.getType());
      }
    }
  }
}
// [END biglake_v1_metastoreservice_databases_list]