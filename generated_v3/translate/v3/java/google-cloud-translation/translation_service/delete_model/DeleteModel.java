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

package com.google.cloud.translate.v3;

// [START translate_v3_translationservice_model_delete]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.longrunning.OperationSnapshot;
import com.google.api.gax.rpc.StatusCode;
import com.google.cloud.translate.v3.DeleteModelMetadata;
import com.google.cloud.translate.v3.ModelName;
import com.google.cloud.translate.v3.TranslationServiceClient;
import com.google.protobuf.Empty;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeleteModel {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String modelId = "example-model-id";
    deleteModel(projectId, locationId, modelId);
  }

  /** Deletes a custom translation model in the specified project and location. */
  public static void deleteModel(String projectId, String locationId, String modelId)
      throws IOException, ExecutionException, InterruptedException {
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      String name = ModelName.of(projectId, locationId, modelId).toString();
      // Wait for the long-running operation via getPollingFuture() because the server
      // omits the Empty payload in the Operation response.
      OperationFuture<Empty, DeleteModelMetadata> operation = client.deleteModelAsync(name);
      OperationSnapshot snapshot = operation.getPollingFuture().get();
      if (snapshot.getErrorCode() != null
          && snapshot.getErrorCode().getCode() != StatusCode.Code.OK) {
        throw new IllegalStateException(
            String.format(
                "DeleteModel failed for %s (%s): %s",
                name, snapshot.getErrorCode().getCode(), snapshot.getErrorMessage()));
      }
      System.out.printf("Deleted model: %s%n", name);
    }
  }
}
// [END translate_v3_translationservice_model_delete]
