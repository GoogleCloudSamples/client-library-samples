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

package com.google.cloud.firestore.v1;

// [START firestore_v1_firestoreadmin_database_create]
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.firestore.admin.v1.Database;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateDatabase {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String databaseId = "example-database-id";
    createDatabase(projectId, databaseId);
  }

  public static void createDatabase(String projectId, String databaseId)
      throws IOException, ExecutionException, InterruptedException {
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      String parent = String.format("projects/%s", projectId);
      Database database =
          Database.newBuilder()
              .setLocationId("nam5")
              .setType(Database.DatabaseType.FIRESTORE_NATIVE)
              .build();

      Database response = client.createDatabaseAsync(parent, database, databaseId).get();
      System.out.println("Created database: " + response.getName());
    }
  }
}
// [END firestore_v1_firestoreadmin_database_create]