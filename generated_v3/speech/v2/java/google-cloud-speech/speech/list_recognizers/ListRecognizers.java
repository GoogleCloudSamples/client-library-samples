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

// [START speech_v2_speech_recognizers_list]
import com.google.cloud.speech.v2.ListRecognizersRequest;
import com.google.cloud.speech.v2.Recognizer;
import com.google.cloud.speech.v2.SpeechClient;
import com.google.cloud.speech.v2.SpeechSettings;
import com.google.protobuf.util.Timestamps;

public class ListRecognizers {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project";
    String locationId = "example-location";
    listRecognizers(projectId, locationId);
  }

  /** Lists Speech-to-Text v2 recognizers in a project and location. */
  public static void listRecognizers(String projectId, String locationId) throws Exception {
    SpeechSettings.Builder settingsBuilder = SpeechSettings.newBuilder();
    if (!"global".equals(locationId)) {
      settingsBuilder.setEndpoint(locationId + "-speech.googleapis.com:443");
    }
    try (SpeechClient client = SpeechClient.create(settingsBuilder.build())) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListRecognizersRequest request =
          ListRecognizersRequest.newBuilder()
              .setParent(parent)
              .build();

      for (Recognizer recognizer : client.listRecognizers(request).iterateAll()) {
        System.out.println("Recognizer name: " + recognizer.getName());
        System.out.println("Display name: " + recognizer.getDisplayName());
        if (recognizer.hasCreateTime()) {
          System.out.println("Creation date: " + Timestamps.toString(recognizer.getCreateTime()));
        }
        System.out.println("State: " + recognizer.getState());
        System.out.println("UID: " + recognizer.getUid());
      }
    }
  }
}
// [END speech_v2_speech_recognizers_list]