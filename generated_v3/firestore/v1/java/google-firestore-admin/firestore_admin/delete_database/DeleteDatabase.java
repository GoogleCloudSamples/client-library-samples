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

// [START firestore_v1_firestoreadmin_database_delete]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.cloud.firestore.v1.FirestoreAdminSettings;
import com.google.firestore.admin.v1.Database;
import com.google.firestore.admin.v1.DatabaseName;
import java.time.Duration;

public class DeleteDatabase {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String databaseId = "example-database-id";
    deleteDatabase(projectId, databaseId);
  }

  public static void deleteDatabase(String projectId, String databaseId) throws Exception {
    FirestoreAdminSettings.Builder settingsBuilder = FirestoreAdminSettings.newBuilder();
    settingsBuilder
        .deleteDatabaseOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                    .setInitialRpcTimeoutDuration(Duration.ofSeconds(60))
                    .setRpcTimeoutMultiplier(1.0)
                    .setMaxRpcTimeoutDuration(Duration.ofSeconds(60))
                    .setTotalTimeoutDuration(Duration.ofMinutes(15))
                    .build()));
    try (FirestoreAdminClient client = FirestoreAdminClient.create(settingsBuilder.build())) {
      String name = DatabaseName.of(projectId, databaseId).toString();
      Database database = client.deleteDatabaseAsync(name).get();
      System.out.println("Deleted database: " + database.getName());
    }
  }
}
// [END firestore_v1_firestoreadmin_database_delete]