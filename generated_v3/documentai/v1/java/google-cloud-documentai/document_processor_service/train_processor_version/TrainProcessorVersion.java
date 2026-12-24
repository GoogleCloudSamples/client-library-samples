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

package com.google.cloud.documentai.v1;

// [START documentai_v1_documentprocessorservice_train_processor_version]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.documentai.v1.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1.ProcessorVersion;
import com.google.cloud.documentai.v1.TrainProcessorVersionRequest;
import com.google.cloud.documentai.v1.TrainProcessorVersionResponse;
import org.threeten.bp.Duration;

public class TrainProcessorVersion {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String processorId = "example-processor-id";
    trainProcessorVersion(projectId, locationId, processorId);
  }

  /** Trains a new processor version for a Document AI processor. */
  public static void trainProcessorVersion(
      String projectId, String locationId, String processorId) throws Exception {
    // Regional Document AI endpoints route requests to the specified processor region.
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentProcessorServiceSettings.Builder settingsBuilder =
        DocumentProcessorServiceSettings.newBuilder().setEndpoint(endpoint);
    settingsBuilder
        .trainProcessorVersionOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelay(Duration.ofSeconds(10))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelay(Duration.ofSeconds(60))
                    .setTotalTimeout(Duration.ofMinutes(45))
                    .build()));

    try (DocumentProcessorServiceClient client =
        DocumentProcessorServiceClient.create(settingsBuilder.build())) {
      String parent =
          String.format("projects/%s/locations/%s/processors/%s", projectId, locationId, processorId);
      ProcessorVersion processorVersion =
          ProcessorVersion.newBuilder().setDisplayName("example-processor-version").build();

      TrainProcessorVersionRequest request =
          TrainProcessorVersionRequest.newBuilder()
              .setParent(parent)
              .setProcessorVersion(processorVersion)
              .setCustomDocumentExtractionOptions(
                  TrainProcessorVersionRequest.CustomDocumentExtractionOptions.newBuilder()
                      .setTrainingMethod(
                          TrainProcessorVersionRequest.CustomDocumentExtractionOptions
                              .TrainingMethod.TEMPLATE_BASED)
                      .build())
              .build();

      // TrainProcessorVersion is a long-running operation; block until completion.
      TrainProcessorVersionResponse response = client.trainProcessorVersionAsync(request).get();
      System.out.println("Trained processor version: " + response.getProcessorVersion());
    }
  }
}
// [END documentai_v1_documentprocessorservice_train_processor_version]