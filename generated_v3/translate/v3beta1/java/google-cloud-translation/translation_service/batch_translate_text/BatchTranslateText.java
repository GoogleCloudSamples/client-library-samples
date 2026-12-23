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

// [START translate_v3beta1_translationservice_batch_translate_text]
import com.google.cloud.translate.v3beta1.BatchTranslateResponse;
import com.google.cloud.translate.v3beta1.BatchTranslateTextRequest;
import com.google.cloud.translate.v3beta1.GcsDestination;
import com.google.cloud.translate.v3beta1.GcsSource;
import com.google.cloud.translate.v3beta1.InputConfig;
import com.google.cloud.translate.v3beta1.LocationName;
import com.google.cloud.translate.v3beta1.OutputConfig;
import com.google.cloud.translate.v3beta1.TranslationServiceClient;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class BatchTranslateText {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String bucketName = "example-bucket-id";
    batchTranslateText(projectId, locationId, bucketName);
  }

  public static void batchTranslateText(String projectId, String locationId, String bucketName)
      throws Exception {
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      String sourceLanguageCode = "en";
      String parent = LocationName.of(projectId, locationId).toString();

      List<String> targetLanguageCodes = Collections.singletonList("es");

      GcsSource gcsSource =
          GcsSource.newBuilder()
              .setInputUri(String.format("gs://%s/input.txt", bucketName))
              .build();
      InputConfig inputConfig =
          InputConfig.newBuilder().setGcsSource(gcsSource).setMimeType("text/plain").build();
      List<InputConfig> inputConfigs = Collections.singletonList(inputConfig);

      GcsDestination gcsDestination =
          GcsDestination.newBuilder()
              .setOutputUriPrefix(String.format("gs://%s/translation-output/", bucketName))
              .build();
      OutputConfig outputConfig =
          OutputConfig.newBuilder().setGcsDestination(gcsDestination).build();

      BatchTranslateTextRequest request =
          BatchTranslateTextRequest.newBuilder()
              .setParent(parent)
              .setSourceLanguageCode(sourceLanguageCode)
              .addAllTargetLanguageCodes(targetLanguageCodes)
              .addAllInputConfigs(inputConfigs)
              .setOutputConfig(outputConfig)
              .build();

      // Wait for the long-running operation to complete
      BatchTranslateResponse response = client.batchTranslateTextAsync(request).get();

      System.out.printf("Total characters: %d%n", response.getTotalCharacters());
      System.out.printf("Translated characters: %d%n", response.getTranslatedCharacters());
    }
  }
}
// [END translate_v3beta1_translationservice_batch_translate_text]