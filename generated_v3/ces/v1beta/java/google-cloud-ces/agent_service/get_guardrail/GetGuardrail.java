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

// [START ces_v1beta_agentservice_guardrail_get]
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.AgentServiceSettings;
import com.google.cloud.ces.v1beta.Guardrail;

public class GetGuardrail {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us";
    String appId = "example-app-id";
    String guardrailId = "example-guardrail-id";
    getGuardrail(projectId, locationId, appId, guardrailId);
  }

  /** Retrieves a CES guardrail by resource name. */
  public static void getGuardrail(
      String projectId, String locationId, String appId, String guardrailId) throws Exception {
    // Initialize HTTP/JSON client that will be automatically closed after use
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/apps/%s/guardrails/%s",
              projectId, locationId, appId, guardrailId);

      Guardrail response = client.getGuardrail(name);
      System.out.println("Resource ID: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      System.out.println("Creation Date: " + response.getCreateTime());
      System.out.println("Description: " + response.getDescription());
      System.out.println("Enabled: " + response.getEnabled());
    }
  }
}
// [END ces_v1beta_agentservice_guardrail_get]