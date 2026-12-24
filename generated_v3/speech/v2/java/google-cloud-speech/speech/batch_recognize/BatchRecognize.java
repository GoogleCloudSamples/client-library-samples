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

package com.google.cloud.speech.v2;

// [START speech_v2_speech_batch_recognize]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.speech.v2.BatchRecognizeFileMetadata;
import com.google.cloud.speech.v2.BatchRecognizeFileResult;
import com.google.cloud.speech.v2.BatchRecognizeRequest;
import com.google.cloud.speech.v2.BatchRecognizeResponse;
import com.google.cloud.speech.v2.InlineOutputConfig;
import com.google.cloud.speech.v2.RecognitionOutputConfig;
import com.google.cloud.speech.v2.SpeechClient;
import com.google.cloud.speech.v2.SpeechSettings;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class BatchRecognize {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String recognizerId = "example-recognizer-id";
    String gcsUri = "gs://example-bucket/audio.wav";
    batchRecognize(projectId, locationId, recognizerId, gcsUri);
  }

  public static void batchRecognize(
      String projectId, String locationId, String recognizerId, String gcsUri) throws Exception {
    SpeechSettings.Builder speechSettingsBuilder = SpeechSettings.newBuilder();
    if (!"global".equals(locationId)) {
      speechSettingsBuilder.setEndpoint(String.format("%s-speech.googleapis.com:443", locationId));
    }

    try (SpeechClient client = SpeechClient.create(speechSettingsBuilder.build())) {
      String recognizer =
          String.format(
              "projects/%s/locations/%s/recognizers/%s", projectId, locationId, recognizerId);
      List<BatchRecognizeFileMetadata> files =
          Collections.singletonList(
              BatchRecognizeFileMetadata.newBuilder().setUri(gcsUri).build());
      RecognitionOutputConfig recognitionOutputConfig =
          RecognitionOutputConfig.newBuilder()
              .setInlineResponseConfig(InlineOutputConfig.newBuilder().build())
              .build();

      BatchRecognizeRequest request =
          BatchRecognizeRequest.newBuilder()
              .setRecognizer(recognizer)
              .addAllFiles(files)
              .setRecognitionOutputConfig(recognitionOutputConfig)
              .build();

      // BatchRecognize is a long-running operation; wait for it to complete.
      BatchRecognizeResponse response = client.batchRecognizeAsync(request).get();

      for (Map.Entry<String, BatchRecognizeFileResult> entry : response.getResultsMap().entrySet()) {
        System.out.printf("File: %s%n", entry.getKey());
        if (!entry.getValue().hasTranscript()) {
          continue;
        }
        entry
            .getValue()
            .getTranscript()
            .getResultsList()
            .stream()
            .flatMap(result -> result.getAlternativesList().stream())
            .forEach(alt -> System.out.printf("Transcript: %s%n", alt.getTranscript()));
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the recognizer exists and the recognizer ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: BatchRecognize request failed for recognizer %s in project %s and location"
                  + " %s: %s",
              recognizerId, projectId, locationId, e.getMessage()));
    } catch (ExecutionException e) {
      System.err.println(
          String.format(
              "Error: BatchRecognize operation failed for recognizer %s in project %s and location"
                  + " %s: %s",
              recognizerId, projectId, locationId, e.getMessage()));
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: BatchRecognize operation was interrupted for recognizer %s in project %s: %s",
              recognizerId, projectId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create SpeechClient in project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END speech_v2_speech_batch_recognize]