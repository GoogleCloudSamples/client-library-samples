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

// [START speech_v2_speech_recognizer_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.speech.v2.GetRecognizerRequest;
import com.google.cloud.speech.v2.Recognizer;
import com.google.cloud.speech.v2.RecognizerName;
import com.google.cloud.speech.v2.SpeechClient;
import com.google.cloud.speech.v2.SpeechSettings;
import java.io.IOException;

public class GetRecognizer {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String recognizerId = "example-recognizer_id";
    getRecognizer(projectId, locationId, recognizerId);
  }

  public static void getRecognizer(String projectId, String locationId, String recognizerId)
      throws Exception {
    SpeechSettings.Builder speechSettingsBuilder = SpeechSettings.newBuilder();
    if (!"global".equalsIgnoreCase(locationId)) {
      speechSettingsBuilder.setEndpoint(String.format("%s-speech.googleapis.com:443", locationId));
    }
    SpeechSettings speechSettings = speechSettingsBuilder.build();

    try (SpeechClient client = SpeechClient.create(speechSettings)) {
      String name = RecognizerName.of(projectId, locationId, recognizerId).toString();

      GetRecognizerRequest request = GetRecognizerRequest.newBuilder().setName(name).build();
      Recognizer recognizer = client.getRecognizer(request);

      System.out.println("Recognizer retrieved: " + recognizer.getName());
      System.out.println("Display name: " + recognizer.getDisplayName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the recognizer exists and the identifier is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetRecognizer request failed for recognizer %s in project %s and location"
                  + " %s: %s",
              recognizerId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Client creation failed for project %s and location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END speech_v2_speech_recognizer_get]