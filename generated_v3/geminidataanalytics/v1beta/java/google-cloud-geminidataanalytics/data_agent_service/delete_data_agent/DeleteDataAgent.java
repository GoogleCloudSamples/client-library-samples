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

package com.google.cloud.geminidataanalytics.v1beta;

// [START geminidataanalytics_v1beta_dataagentservice_dataagent_delete]
import com.google.cloud.geminidataanalytics.v1beta.DataAgentServiceClient;

import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteDataAgent {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataAgentId = "example-data_agent_id";
    deleteDataAgent(projectId, locationId, dataAgentId);
  }

  public static void deleteDataAgent(String projectId, String locationId, String dataAgentId)
      throws Exception {
    try (DataAgentServiceClient client = DataAgentServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/dataAgents/%s", projectId, locationId, dataAgentId);

      // Wait for the long-running operation to complete.
      client.deleteDataAgentAsync(name).get(5, TimeUnit.MINUTES);
      System.out.printf("Deleted DataAgent: %s%n", name);
    }
  }
}
// [END geminidataanalytics_v1beta_dataagentservice_dataagent_delete]