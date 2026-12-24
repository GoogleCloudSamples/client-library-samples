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

// [START ces_v1beta_sessionservice_run_session]
import com.google.cloud.ces.v1beta.RunSessionRequest;
import com.google.cloud.ces.v1beta.RunSessionResponse;
import com.google.cloud.ces.v1beta.SessionConfig;
import com.google.cloud.ces.v1beta.SessionInput;
import com.google.cloud.ces.v1beta.SessionOutput;
import com.google.cloud.ces.v1beta.SessionServiceClient;
import com.google.cloud.ces.v1beta.SessionServiceSettings;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class RunSession {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String sessionId = "example-session-id";
    runSession(projectId, locationId, appId, sessionId);
  }

  /** Initiates a single-turn interaction with a CES agent within a session. */
  public static void runSession(
      String projectId, String locationId, String appId, String sessionId) throws IOException {
    // Initialize the client using HTTP/JSON transport and Application Default Credentials (ADC)
    SessionServiceSettings settings = SessionServiceSettings.newHttpJsonBuilder().build();
    try (SessionServiceClient client = SessionServiceClient.create(settings)) {
      // Set the session path targeting the deployed application
      SessionConfig config =
          SessionConfig.newBuilder()
              .setSession(
                  String.format(
                      "projects/%s/locations/%s/apps/%s/sessions/%s",
                      projectId, locationId, appId, sessionId))
              .build();

      // Provide the user conversational turn input
      List<SessionInput> inputs =
          Collections.singletonList(SessionInput.newBuilder().setText("Hello").build());

      RunSessionRequest request =
          RunSessionRequest.newBuilder()
              .setConfig(config)
              .addAllInputs(inputs)
              .build();

      RunSessionResponse response = client.runSession(request);
      System.out.println("Outputs count: " + response.getOutputsCount());
      for (SessionOutput output : response.getOutputsList()) {
        if (output.hasText()) {
          System.out.println("Output text: " + output.getText());
        }
      }
    }
  }
}
// [END ces_v1beta_sessionservice_run_session]