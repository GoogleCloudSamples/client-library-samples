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

// [START speech_v2_speech_recognizer_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.speech.v2.Recognizer;
import com.google.cloud.speech.v2.RecognizerName;
import com.google.cloud.speech.v2.SpeechClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeleteRecognizer {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String recognizerId = "example-recognizer_id";
    deleteRecognizer(projectId, locationId, recognizerId);
  }

  public static void deleteRecognizer(String projectId, String locationId, String recognizerId)
      throws Exception {
    try (SpeechClient client = SpeechClient.create()) {
      String name = RecognizerName.of(projectId, locationId, recognizerId).toString();

      // DeleteRecognizer initiates a long-running operation; block until deletion finishes.
      Recognizer response = client.deleteRecognizerAsync(name).get();
      System.out.println("Deleted recognizer: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the recognizer exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteRecognizer request failed for recognizer %s in project %s and location %s: %s",
              recognizerId, projectId, locationId, e.getMessage()));
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the recognizer exists and the ID is correct: " + cause.getMessage());
      } else if (cause instanceof ApiException) {
        System.err.println(
            String.format(
                "Error: DeleteRecognizer operation failed for recognizer %s in project %s and location %s: %s",
                recognizerId, projectId, locationId, cause.getMessage()));
      } else {
        System.err.println(
            String.format(
                "Error: DeleteRecognizer operation failed for recognizer %s in project %s and location %s: %s",
                recognizerId, projectId, locationId, e.getMessage()));
      }
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: DeleteRecognizer operation was interrupted for recognizer %s in project %s and location %s: %s",
              recognizerId, projectId, locationId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: SpeechClient creation failed for project %s and location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END speech_v2_speech_recognizer_delete]