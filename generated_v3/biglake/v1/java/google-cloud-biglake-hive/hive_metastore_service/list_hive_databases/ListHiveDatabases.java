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

// [START biglake_v1_hivemetastoreservice_hivedatabases_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.biglake.hive.v1.HiveDatabase;
import com.google.cloud.biglake.hive.v1.HiveMetastoreServiceClient;
import java.io.IOException;

public class ListHiveDatabases {

  public static void main(String[] args) throws IOException {
    String catalogId = "example-catalog-id";
    String projectId = "example-project-id";
    listHiveDatabases(catalogId, projectId);
  }

  /**
   * Lists all Hive databases in a specified BigLake catalog.
   *
   * @param catalogId The ID of the Hive catalog to list databases from.
   * @param projectId The Google Cloud project ID.
   */
  public static void listHiveDatabases(String catalogId, String projectId) throws IOException {
    String parent = String.format("projects/%s/catalogs/%s", projectId, catalogId);
    try (HiveMetastoreServiceClient client = HiveMetastoreServiceClient.create()) {
      for (HiveDatabase database : client.listHiveDatabases(parent).iterateAll()) {
        System.out.println("Resource ID: " + database.getName());
        if (database.hasCreateTime()) {
          System.out.println("Creation Date: " + database.getCreateTime());
        }
        System.out.println("Description: " + database.getDescription());
        System.out.println("Location URI: " + database.getLocationUri());
      }
    } catch (ApiException e) {
      System.err.println(
          "error: Failed to list Hive databases for projectId="
              + projectId
              + ", catalogId="
              + catalogId
              + ": "
              + e.getMessage());
      throw e;
    }
  }
}
// [END biglake_v1_hivemetastoreservice_hivedatabases_list]