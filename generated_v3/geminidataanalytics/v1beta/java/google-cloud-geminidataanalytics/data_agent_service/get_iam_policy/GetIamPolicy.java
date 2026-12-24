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

// [START geminidataanalytics_v1beta_dataagentservice_iampolicy_get]
import com.google.cloud.geminidataanalytics.v1beta.DataAgentServiceClient;
import com.google.iam.v1.GetIamPolicyRequest;
import com.google.iam.v1.Policy;
import java.io.IOException;

public class GetIamPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "global";
    String dataAgentId = "example-data_agent_id";
    getIamPolicy(projectId, locationId, dataAgentId);
  }

  /** Retrieves the IAM policy for a DataAgent. */
  public static void getIamPolicy(String projectId, String locationId, String dataAgentId)
      throws Exception {
    try (DataAgentServiceClient client = DataAgentServiceClient.create()) {
      String resource =
          String.format(
              "projects/%s/locations/%s/dataAgents/%s", projectId, locationId, dataAgentId);

      GetIamPolicyRequest request = GetIamPolicyRequest.newBuilder().setResource(resource).build();

      Policy response = client.getIamPolicy(request);
      System.out.println("Retrieved IAM policy version: " + response.getVersion());
    }
  }
}
// [END geminidataanalytics_v1beta_dataagentservice_iampolicy_get]