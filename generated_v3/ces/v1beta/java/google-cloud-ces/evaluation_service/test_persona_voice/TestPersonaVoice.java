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

package com.google.cloud.ces.v1beta;

// [START ces_v1beta_evaluationservice_test_persona_voice]
import com.google.cloud.ces.v1beta.EvaluationServiceClient;
import com.google.cloud.ces.v1beta.TestPersonaVoiceRequest;
import com.google.cloud.ces.v1beta.TestPersonaVoiceResponse;
import java.io.IOException;

public class TestPersonaVoice {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String personaId = "example-persona-id";
    testPersonaVoice(projectId, locationId, appId, personaId);
  }

  public static void testPersonaVoice(
      String projectId, String locationId, String appId, String personaId) throws Exception {
    try (EvaluationServiceClient client = EvaluationServiceClient.create()) {
      String text = "Hello, how can I help you today?";
      String app = String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);

      TestPersonaVoiceRequest request =
          TestPersonaVoiceRequest.newBuilder()
              .setApp(app)
              .setPersonaId(personaId)
              .setText(text)
              .build();

      TestPersonaVoiceResponse response = client.testPersonaVoice(request);
      System.out.println("Audio content size: " + response.getAudio().size() + " bytes");
    }
  }
}
// [END ces_v1beta_evaluationservice_test_persona_voice]