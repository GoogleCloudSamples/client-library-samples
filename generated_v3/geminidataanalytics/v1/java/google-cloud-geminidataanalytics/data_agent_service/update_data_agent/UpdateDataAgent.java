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

// [START geminidataanalytics_v1_dataagentservice_dataagent_update]
import com.google.cloud.geminidataanalytics.v1.DataAgent;
import com.google.cloud.geminidataanalytics.v1.DataAgentName;
import com.google.cloud.geminidataanalytics.v1.DataAgentServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateDataAgent {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataAgentId = "example-data_agent_id";
    updateDataAgent(projectId, locationId, dataAgentId);
  }

  public static void updateDataAgent(String projectId, String locationId, String dataAgentId)
      throws Exception {
    try (DataAgentServiceClient client = DataAgentServiceClient.create()) {
      DataAgent dataAgent =
          DataAgent.newBuilder()
              .setName(DataAgentName.of(projectId, locationId, dataAgentId).toString())
              .setDescription("Updated description for the data agent")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      DataAgent response =
          client.updateDataAgentAsync(dataAgent, updateMask).get(5, TimeUnit.MINUTES);
      System.out.printf("Updated Data Agent: %s%n", response.getName());
    }
  }
}
// [END geminidataanalytics_v1_dataagentservice_dataagent_update]