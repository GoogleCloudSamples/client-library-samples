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

package com.google.cloud.translate.v3beta1;

// [START translate_v3beta1_translationservice_batch_translate_document]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.translate.v3beta1.BatchDocumentInputConfig;
import com.google.cloud.translate.v3beta1.BatchDocumentOutputConfig;
import com.google.cloud.translate.v3beta1.BatchTranslateDocumentRequest;
import com.google.cloud.translate.v3beta1.BatchTranslateDocumentResponse;
import com.google.cloud.translate.v3beta1.GcsDestination;
import com.google.cloud.translate.v3beta1.GcsSource;
import com.google.cloud.translate.v3beta1.LocationName;
import com.google.cloud.translate.v3beta1.TranslationServiceClient;
import com.google.cloud.translate.v3beta1.TranslationServiceSettings;
import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class BatchTranslateDocument {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String bucketName = "example-bucket-id";
    batchTranslateDocument(projectId, locationId, bucketName);
  }

  /**
   * Translates a batch of documents in Cloud Storage using the Cloud Translation API.
   */
  public static void batchTranslateDocument(
      String projectId, String locationId, String bucketName) throws Exception {
    TranslationServiceSettings.Builder settingsBuilder = TranslationServiceSettings.newBuilder();
    settingsBuilder
        .batchTranslateDocumentOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                    .setInitialRpcTimeoutDuration(Duration.ZERO)
                    .setRpcTimeoutMultiplier(1.0)
                    .setMaxRpcTimeoutDuration(Duration.ZERO)
                    .setTotalTimeoutDuration(Duration.ofMinutes(15))
                    .build()));

    try (TranslationServiceClient client =
        TranslationServiceClient.create(settingsBuilder.build())) {
      String parent = LocationName.of(projectId, locationId).toString();
      List<BatchDocumentInputConfig> inputConfigs =
          Collections.singletonList(
              BatchDocumentInputConfig.newBuilder()
                  .setGcsSource(
                      GcsSource.newBuilder()
                          .setInputUri("gs://" + bucketName + "/document.pdf")
                          .build())
                  .build());
      String sourceLanguageCode = "en-US";
      List<String> targetLanguageCodes = Collections.singletonList("fr-FR");
      BatchDocumentOutputConfig outputConfig =
          BatchDocumentOutputConfig.newBuilder()
              .setGcsDestination(
                  GcsDestination.newBuilder()
                      .setOutputUriPrefix("gs://" + bucketName + "/output/")
                      .build())
              .build();

      BatchTranslateDocumentRequest request =
          BatchTranslateDocumentRequest.newBuilder()
              .setParent(parent)
              .setSourceLanguageCode(sourceLanguageCode)
              .addAllTargetLanguageCodes(targetLanguageCodes)
              .addAllInputConfigs(inputConfigs)
              .setOutputConfig(outputConfig)
              .build();

      // Submit the batch document translation operation and wait for completion.
      BatchTranslateDocumentResponse response = client.batchTranslateDocumentAsync(request).get();

      System.out.printf("Total pages: %d%n", response.getTotalPages());
      System.out.printf("Translated pages: %d%n", response.getTranslatedPages());
    }
  }
}
// [END translate_v3beta1_translationservice_batch_translate_document]