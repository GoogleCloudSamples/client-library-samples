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

// [START firestore_v1_firestoreadmin_database_update]
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.firestore.admin.v1.Database;
import com.google.firestore.admin.v1.Database.DeleteProtectionState;
import com.google.firestore.admin.v1.DatabaseName;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateDatabase {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String databaseId = "(default)";
    updateDatabase(projectId, databaseId);
  }

  public static void updateDatabase(String projectId, String databaseId) throws Exception {
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      Database database =
          Database.newBuilder()
              .setName(DatabaseName.of(projectId, databaseId).toString())
              .setDeleteProtectionState(DeleteProtectionState.DELETE_PROTECTION_ENABLED)
              .build();
      FieldMask updateMask =
          FieldMask.newBuilder().addPaths("delete_protection_state").build();

      Database response =
          client.updateDatabaseAsync(database, updateMask).get(120, TimeUnit.SECONDS);

      System.out.println("Updated database: " + response.getName());
      System.out.println("Delete protection state: " + response.getDeleteProtectionState());
    }
  }
}
// [END firestore_v1_firestoreadmin_database_update]