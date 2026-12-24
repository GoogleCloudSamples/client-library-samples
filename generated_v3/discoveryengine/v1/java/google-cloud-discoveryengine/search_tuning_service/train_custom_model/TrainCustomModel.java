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

package com.google.cloud.discoveryengine.v1;

// [START discoveryengine_v1_searchtuningservice_train_custom_model]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.discoveryengine.v1.SearchTuningServiceClient;
import com.google.cloud.discoveryengine.v1.TrainCustomModelMetadata;
import com.google.cloud.discoveryengine.v1.TrainCustomModelRequest;
import com.google.cloud.discoveryengine.v1.TrainCustomModelResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class TrainCustomModel {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String collectionId = "default_collection";
    String dataStoreId = "example-data-store-id";
    trainCustomModel(projectId, locationId, collectionId, dataStoreId);
  }

  public static void trainCustomModel(
      String projectId, String locationId, String collectionId, String dataStoreId)
      throws Exception {
    try (SearchTuningServiceClient client = SearchTuningServiceClient.create()) {
      String dataStore =
          String.format(
              "projects/%s/locations/%s/collections/%s/dataStores/%s",
              projectId, locationId, collectionId, dataStoreId);

      String bucketName = projectId + "-" + dataStoreId;
      TrainCustomModelRequest.GcsTrainingInput gcsTrainingInput =
          TrainCustomModelRequest.GcsTrainingInput.newBuilder()
              .setCorpusDataPath("gs://" + bucketName + "/corpus.jsonl")
              .setQueryDataPath("gs://" + bucketName + "/queries.jsonl")
              .setTrainDataPath("gs://" + bucketName + "/train.tsv")
              .build();

      String modelType = "search-tuning";

      TrainCustomModelRequest request =
          TrainCustomModelRequest.newBuilder()
              .setDataStore(dataStore)
              .setGcsTrainingInput(gcsTrainingInput)
              .setModelType(modelType)
              .build();

      // Start the long-running operation and verify the operation is created.
      OperationFuture<TrainCustomModelResponse, TrainCustomModelMetadata> operation =
          client.trainCustomModelAsync(request);
      String operationName = operation.getName();

      System.out.println("Training operation started: " + operationName);
      if (operation.isDone()) {
        TrainCustomModelResponse response = operation.get();
        System.out.println("Model name: " + response.getModelName());
        System.out.println("Model status: " + response.getModelStatus());
      }
    }
  }
}
// [END discoveryengine_v1_searchtuningservice_train_custom_model]