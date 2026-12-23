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

// [START ces_v1_agentservice_guardrails_list]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.AgentServiceSettings;
import com.google.cloud.ces.v1.Guardrail;
import com.google.cloud.ces.v1.ListGuardrailsRequest;
import java.io.IOException;

public class ListGuardrails {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String appId = "example-app_id";
    listGuardrails(projectId, locationId, appId);
  }

  public static void listGuardrails(String projectId, String locationId, String appId)
      throws Exception {
    try (AgentServiceClient client =
        AgentServiceClient.create(AgentServiceSettings.newHttpJsonBuilder().build())) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);
      ListGuardrailsRequest request =
          ListGuardrailsRequest.newBuilder().setParent(parent).build();

      for (Guardrail guardrail : client.listGuardrails(request).iterateAll()) {
        System.out.println("Guardrail name: " + guardrail.getName());
        System.out.println("Display name: " + guardrail.getDisplayName());
      }
    }
  }
}
// [END ces_v1_agentservice_guardrails_list]