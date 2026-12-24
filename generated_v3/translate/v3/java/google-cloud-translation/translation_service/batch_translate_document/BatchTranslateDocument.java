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

// [START translate_v3_translationservice_batch_translate_document]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.translate.v3.BatchDocumentInputConfig;
import com.google.cloud.translate.v3.BatchDocumentOutputConfig;
import com.google.cloud.translate.v3.BatchTranslateDocumentRequest;
import com.google.cloud.translate.v3.BatchTranslateDocumentResponse;
import com.google.cloud.translate.v3.GcsDestination;
import com.google.cloud.translate.v3.GcsSource;
import com.google.cloud.translate.v3.LocationName;
import com.google.cloud.translate.v3.TranslationServiceClient;
import com.google.cloud.translate.v3.TranslationServiceSettings;
import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class BatchTranslateDocument {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    // Batch translation requires a regional location; 'global' is not supported.
    String locationId = "us-central1";
    String bucketName = "example-bucket";
    batchTranslateDocument(projectId, locationId, bucketName);
  }

  /**
   * Translates a document in Cloud Storage asynchronously and writes the output to Cloud Storage.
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
      String sourceLanguageCode = "en";
      List<String> targetLanguageCodes = Collections.singletonList("es");
      String inputUri = String.format("gs://%s/document.docx", bucketName);
      String outputUriPrefix = String.format("gs://%s/output/", bucketName);

      List<BatchDocumentInputConfig> inputConfigs =
          Collections.singletonList(
              BatchDocumentInputConfig.newBuilder()
                  .setGcsSource(GcsSource.newBuilder().setInputUri(inputUri).build())
                  .build());

      BatchDocumentOutputConfig outputConfig =
          BatchDocumentOutputConfig.newBuilder()
              .setGcsDestination(
                  GcsDestination.newBuilder().setOutputUriPrefix(outputUriPrefix).build())
              .build();

      BatchTranslateDocumentRequest request =
          BatchTranslateDocumentRequest.newBuilder()
              .setParent(parent)
              .setSourceLanguageCode(sourceLanguageCode)
              .addAllTargetLanguageCodes(targetLanguageCodes)
              .addAllInputConfigs(inputConfigs)
              .setOutputConfig(outputConfig)
              .build();

      // BatchTranslateDocument is a long-running operation; wait for it to complete.
      BatchTranslateDocumentResponse response = client.batchTranslateDocumentAsync(request).get();

      System.out.printf("Total pages: %d%n", response.getTotalPages());
      System.out.printf("Translated pages: %d%n", response.getTranslatedPages());
      if (response.getFailedPages() > 0) {
        System.out.printf("Failed pages: %d%n", response.getFailedPages());
      }
    }
  }
}
// [END translate_v3_translationservice_batch_translate_document]