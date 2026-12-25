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

// [START firestore_v1_firestoreadmin_index_create]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.cloud.firestore.v1.FirestoreAdminSettings;
import com.google.firestore.admin.v1.Index;
import java.time.Duration;

public class CreateIndex {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String databaseId = "example-database-id";
    String collectionId = "example-collection-id";
    createIndex(projectId, databaseId, collectionId);
  }

  /** Creates a composite index in Cloud Firestore. */
  public static void createIndex(String projectId, String databaseId, String collectionId)
      throws Exception {
    FirestoreAdminSettings.Builder settingsBuilder = FirestoreAdminSettings.newBuilder();
    settingsBuilder
        .createIndexOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                    .setInitialRpcTimeoutDuration(Duration.ofSeconds(30))
                    .setRpcTimeoutMultiplier(1.0)
                    .setMaxRpcTimeoutDuration(Duration.ofSeconds(30))
                    .setTotalTimeoutDuration(Duration.ofMinutes(15))
                    .build()));

    try (FirestoreAdminClient client = FirestoreAdminClient.create(settingsBuilder.build())) {
      String parent =
          String.format(
              "projects/%s/databases/%s/collectionGroups/%s", projectId, databaseId, collectionId);

      Index index =
          Index.newBuilder()
              .setQueryScope(Index.QueryScope.COLLECTION)
              .addFields(
                  Index.IndexField.newBuilder()
                      .setFieldPath("field1")
                      .setOrder(Index.IndexField.Order.ASCENDING)
                      .build())
              .addFields(
                  Index.IndexField.newBuilder()
                      .setFieldPath("field2")
                      .setOrder(Index.IndexField.Order.DESCENDING)
                      .build())
              .build();

      Index createdIndex = client.createIndexAsync(parent, index).get();
      System.out.println("Created index: " + createdIndex.getName());
    }
  }
}
// [END firestore_v1_firestoreadmin_index_create]