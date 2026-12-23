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

package com.google.cloud.geminidataanalytics.v1;

// [START geminidataanalytics_v1_dataagentservice_dataagent_get]
import com.google.cloud.geminidataanalytics.v1.DataAgent;
import com.google.cloud.geminidataanalytics.v1.DataAgentServiceClient;
import com.google.cloud.geminidataanalytics.v1.GetDataAgentRequest;
import java.io.IOException;

public class GetDataAgent {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataAgentId = "example-data-agent-id";
    getDataAgent(projectId, locationId, dataAgentId);
  }

  public static void getDataAgent(String projectId, String locationId, String dataAgentId)
      throws IOException {
    // Initialize client within try-with-resources to ensure automatic cleanup
    try (DataAgentServiceClient client = DataAgentServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/dataAgents/%s", projectId, locationId, dataAgentId);

      GetDataAgentRequest request = GetDataAgentRequest.newBuilder().setName(name).build();

      DataAgent response = client.getDataAgent(request);
      System.out.println("Retrieved DataAgent: " + response.getName());
    }
  }
}
// [END geminidataanalytics_v1_dataagentservice_dataagent_get]