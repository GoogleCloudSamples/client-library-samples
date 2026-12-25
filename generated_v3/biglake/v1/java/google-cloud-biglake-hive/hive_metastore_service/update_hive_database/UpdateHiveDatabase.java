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

// [START biglake_v1_hivemetastoreservice_hivedatabase_update]
import com.google.cloud.biglake.hive.v1.HiveDatabase;
import com.google.cloud.biglake.hive.v1.HiveMetastoreServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateHiveDatabase {

  public static void main(String[] args) throws IOException {
    String databaseId = "example-database-id";
    String catalogId = "example-catalog-id";
    String projectId = "example-project-id";
    updateHiveDatabase(databaseId, catalogId, projectId);
  }

  public static void updateHiveDatabase(
      String databaseId, String catalogId, String projectId) throws IOException {
    try (HiveMetastoreServiceClient client = HiveMetastoreServiceClient.create()) {
      HiveDatabase hiveDatabase =
          HiveDatabase.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/catalogs/%s/databases/%s", projectId, catalogId, databaseId))
              .setDescription("Updated database description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      HiveDatabase response = client.updateHiveDatabase(hiveDatabase, updateMask);
      System.out.println("Updated Hive database: " + response.getName());
    }
  }
}
// [END biglake_v1_hivemetastoreservice_hivedatabase_update]