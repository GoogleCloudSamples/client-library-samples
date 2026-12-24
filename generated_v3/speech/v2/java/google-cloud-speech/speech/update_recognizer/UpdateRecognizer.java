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

// [START speech_v2_speech_recognizer_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.speech.v2.Recognizer;
import com.google.cloud.speech.v2.RecognizerName;
import com.google.cloud.speech.v2.SpeechClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateRecognizer {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String recognizerId = "example-recognizer_id";
    updateRecognizer(projectId, locationId, recognizerId);
  }

  public static void updateRecognizer(String projectId, String locationId, String recognizerId)
      throws Exception {
    try (SpeechClient client = SpeechClient.create()) {
      // Build the recognizer resource with the updated display name.
      Recognizer recognizer =
          Recognizer.newBuilder()
              .setName(RecognizerName.of(projectId, locationId, recognizerId).toString())
              .setDisplayName("Updated Speech Recognizer")
              .build();

      // Specify which fields to update in the recognizer.
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      // UpdateRecognizer is a long-running operation; wait for it to complete.
      Recognizer updatedRecognizer = client.updateRecognizerAsync(recognizer, updateMask).get();

      System.out.println("Updated recognizer: " + updatedRecognizer.getName());
      System.out.println("Updated display name: " + updatedRecognizer.getDisplayName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateRecognizer request failed for recognizer %s in project %s at location"
                  + " %s: %s",
              recognizerId, projectId, locationId, e.getMessage()));
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            String.format(
                "Error: UpdateRecognizer request failed for recognizer %s in project %s at location"
                    + " %s: %s",
                recognizerId, projectId, locationId, e.getCause().getMessage()));
      } else {
        System.err.println(
            String.format(
                "Error: UpdateRecognizer operation failed for recognizer %s in project %s at"
                    + " location %s: %s",
                recognizerId, projectId, locationId, e.getMessage()));
      }
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: UpdateRecognizer operation interrupted for recognizer %s in project %s at"
                  + " location %s: %s",
              recognizerId, projectId, locationId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create SpeechClient for project %s at location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END speech_v2_speech_recognizer_update]