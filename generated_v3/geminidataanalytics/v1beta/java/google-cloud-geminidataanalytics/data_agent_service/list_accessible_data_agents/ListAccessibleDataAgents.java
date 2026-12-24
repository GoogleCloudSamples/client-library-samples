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

// [START geminidataanalytics_v1beta_dataagentservice_accessibledataagents_list]
import com.google.cloud.geminidataanalytics.v1beta.DataAgent;
import com.google.cloud.geminidataanalytics.v1beta.DataAgentServiceClient;
import com.google.cloud.geminidataanalytics.v1beta.ListAccessibleDataAgentsRequest;

public class ListAccessibleDataAgents {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    listAccessibleDataAgents(projectId, locationId);
  }

  /** Lists accessible data agents in the specified project and location. */
  public static void listAccessibleDataAgents(String projectId, String locationId)
      throws Exception {
    try (DataAgentServiceClient client = DataAgentServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      ListAccessibleDataAgentsRequest request =
          ListAccessibleDataAgentsRequest.newBuilder().setParent(parent).build();

      int count = 0;
      for (DataAgent dataAgent : client.listAccessibleDataAgents(request).iterateAll()) {
        System.out.println("Data agent: " + dataAgent.getName());
        count++;
      }
      System.out.println("Total accessible data agents: " + count);
    }
  }
}
// [END geminidataanalytics_v1beta_dataagentservice_accessibledataagents_list]