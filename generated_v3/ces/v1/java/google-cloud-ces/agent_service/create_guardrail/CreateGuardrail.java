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

package com.google.cloud.ces.v1;

// [START ces_v1_agentservice_guardrail_create]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.CreateGuardrailRequest;
import com.google.cloud.ces.v1.Guardrail;
import com.google.cloud.ces.v1.Guardrail.ContentFilter;
import java.io.IOException;

public class CreateGuardrail {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String guardrailId = "example-guardrail-id";
    createGuardrail(projectId, locationId, appId, guardrailId);
  }

  public static void createGuardrail(
      String projectId, String locationId, String appId, String guardrailId) throws IOException {
    try (AgentServiceClient client = AgentServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);

      ContentFilter contentFilter =
          ContentFilter.newBuilder()
              .setMatchType(ContentFilter.MatchType.SIMPLE_STRING_MATCH)
              .addBannedContents("confidential")
              .addBannedContents("prohibited")
              .build();

      Guardrail guardrail =
          Guardrail.newBuilder()
              .setDisplayName("example-guardrail")
              .setEnabled(true)
              .setContentFilter(contentFilter)
              .build();

      CreateGuardrailRequest request =
          CreateGuardrailRequest.newBuilder()
              .setParent(parent)
              .setGuardrailId(guardrailId)
              .setGuardrail(guardrail)
              .build();

      Guardrail response = client.createGuardrail(request);
      System.out.println("Created guardrail: " + response.getName());
    }
  }
}
// [END ces_v1_agentservice_guardrail_create]