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

// [START firestore_v1_firestoreadmin_field_update]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.cloud.firestore.v1.FirestoreAdminSettings;
import com.google.firestore.admin.v1.Field;
import com.google.firestore.admin.v1.Index;
import com.google.firestore.admin.v1.UpdateFieldRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateField {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String databaseId = "example-database-id";
    String collectionId = "example-collection-id";
    String fieldId = "example-field-id";
    updateField(projectId, databaseId, collectionId, fieldId);
  }

  public static void updateField(
      String projectId, String databaseId, String collectionId, String fieldId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    FirestoreAdminSettings.Builder settingsBuilder = FirestoreAdminSettings.newBuilder();
    settingsBuilder
        .updateFieldOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(30))
                    .setInitialRpcTimeoutDuration(Duration.ofSeconds(60))
                    .setRpcTimeoutMultiplier(1.0)
                    .setMaxRpcTimeoutDuration(Duration.ofSeconds(60))
                    .setTotalTimeoutDuration(Duration.ofMinutes(10))
                    .build()));

    try (FirestoreAdminClient client = FirestoreAdminClient.create(settingsBuilder.build())) {
      Index singleFieldIndex =
          Index.newBuilder()
              .setQueryScope(Index.QueryScope.COLLECTION)
              .addFields(
                  Index.IndexField.newBuilder()
                      .setFieldPath(fieldId)
                      .setOrder(Index.IndexField.Order.ASCENDING)
                      .build())
              .build();

      Field.IndexConfig indexConfig =
          Field.IndexConfig.newBuilder()
              .addIndexes(singleFieldIndex)
              .build();

      String fieldResourceName =
          String.format(
              "projects/%s/databases/%s/collectionGroups/%s/fields/%s",
              projectId, databaseId, collectionId, fieldId);

      Field field =
          Field.newBuilder()
              .setName(fieldResourceName)
              .setIndexConfig(indexConfig)
              .build();

      FieldMask updateMask =
          FieldMask.newBuilder()
              .addPaths("index_config")
              .build();

      UpdateFieldRequest request =
          UpdateFieldRequest.newBuilder()
              .setField(field)
              .setUpdateMask(updateMask)
              .build();

      // UpdateField initiates a long-running operation
      Field updatedField = client.updateFieldAsync(request).get(10, TimeUnit.MINUTES);
      System.out.println("Updated field: " + updatedField.getName());
    }
  }
}
// [END firestore_v1_firestoreadmin_field_update]