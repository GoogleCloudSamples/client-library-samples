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

// [START translate_v3_translationservice_batch_translate_text]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.translate.v3.BatchTranslateMetadata;
import com.google.cloud.translate.v3.BatchTranslateResponse;
import com.google.cloud.translate.v3.BatchTranslateTextRequest;
import com.google.cloud.translate.v3.GcsDestination;
import com.google.cloud.translate.v3.GcsSource;
import com.google.cloud.translate.v3.InputConfig;
import com.google.cloud.translate.v3.LocationName;
import com.google.cloud.translate.v3.OutputConfig;
import com.google.cloud.translate.v3.TranslationServiceClient;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class BatchTranslateText {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String inputUri = "gs://example-bucket/input.txt";
    String outputUriPrefix = "gs://example-bucket/output/";
    batchTranslateText(projectId, locationId, inputUri, outputUriPrefix);
  }

  /** Translates text from a Cloud Storage input file in a batch operation. */
  public static void batchTranslateText(
      String projectId, String locationId, String inputUri, String outputUriPrefix)
      throws Exception {
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      String sourceLanguageCode = "en";
      List<String> targetLanguageCodes = Collections.singletonList("es");
      InputConfig inputConfigs =
          InputConfig.newBuilder()
              .setGcsSource(GcsSource.newBuilder().setInputUri(inputUri).build())
              .setMimeType("text/plain")
              .build();
      OutputConfig outputConfig =
          OutputConfig.newBuilder()
              .setGcsDestination(
                  GcsDestination.newBuilder().setOutputUriPrefix(outputUriPrefix).build())
              .build();

      BatchTranslateTextRequest request =
          BatchTranslateTextRequest.newBuilder()
              .setParent(parent)
              .setSourceLanguageCode(sourceLanguageCode)
              .addAllTargetLanguageCodes(targetLanguageCodes)
              .addInputConfigs(inputConfigs)
              .setOutputConfig(outputConfig)
              .build();

      OperationFuture<BatchTranslateResponse, BatchTranslateMetadata> future =
          client.batchTranslateTextAsync(request);

      // Wait for the long-running operation to complete.
      BatchTranslateResponse response = future.get();

      System.out.printf("Total characters: %d%n", response.getTotalCharacters());
      System.out.printf("Translated characters: %d%n", response.getTranslatedCharacters());
    }
  }
}
// [END translate_v3_translationservice_batch_translate_text]