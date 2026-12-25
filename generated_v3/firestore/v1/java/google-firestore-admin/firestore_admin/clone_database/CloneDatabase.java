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

// [START firestore_v1_firestoreadmin_clone_database]
import com.google.firestore.admin.v1.CloneDatabaseRequest;
import com.google.firestore.admin.v1.Database;
import com.google.firestore.admin.v1.PitrSnapshot;
import com.google.protobuf.Timestamp;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class CloneDatabase {

  public static void main(String[] args) throws Exception {
    String databaseId = "example-database-id";
    String projectId = "example-project-id";
    String sourceDatabaseId = "example-source-database-id";
    cloneDatabase(databaseId, projectId, sourceDatabaseId);
  }

  public static void cloneDatabase(String databaseId, String projectId, String sourceDatabaseId)
      throws Exception {
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      String parent = String.format("projects/%s", projectId);

      // Specify a point-in-time recovery timestamp on an exact minute within the retention window.
      Instant snapshotInstant = Instant.now().minusSeconds(240).truncatedTo(ChronoUnit.MINUTES);
      Timestamp snapshotTime =
          Timestamp.newBuilder()
              .setSeconds(snapshotInstant.getEpochSecond())
              .build();

      PitrSnapshot pitrSnapshot =
          PitrSnapshot.newBuilder()
              .setDatabase(String.format("projects/%s/databases/%s", projectId, sourceDatabaseId))
              .setSnapshotTime(snapshotTime)
              .build();

      CloneDatabaseRequest request =
          CloneDatabaseRequest.newBuilder()
              .setParent(parent)
              .setDatabaseId(databaseId)
              .setPitrSnapshot(pitrSnapshot)
              .build();

      Database database = client.cloneDatabaseAsync(request).get();
      System.out.printf("Database cloned: %s%n", database.getName());
    }
  }
}
// [END firestore_v1_firestoreadmin_clone_database]