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

package com.google.storagetransfer.v1.proto;

// [START storagetransfer_proto_storagetransferservice_agentpool_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.storagetransfer.v1.proto.StorageTransferServiceClient;
import com.google.storagetransfer.v1.proto.TransferProto.GetAgentPoolRequest;
import com.google.storagetransfer.v1.proto.TransferTypes.AgentPool;
import java.io.IOException;

public class GetAgentPool {

  public static void main(String[] args) throws IOException {
    // TODO(developer): Replace these variables before running the sample.
    String projectId = "example-project-id";
    String agentPoolId = "example-agent-pool-id";
    getAgentPool(projectId, agentPoolId);
  }

  // Obtains the configuration details of an existing Storage Transfer Service agent pool.
  public static void getAgentPool(String projectId, String agentPoolId) throws IOException {
    try (StorageTransferServiceClient client = StorageTransferServiceClient.create()) {
      String name = String.format("projects/%s/agentPools/%s", projectId, agentPoolId);
      GetAgentPoolRequest request = GetAgentPoolRequest.newBuilder().setName(name).build();

      AgentPool response = client.getAgentPool(request);
      System.out.println("Retrieved agent pool: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      System.out.println("State: " + response.getState());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the agent pool exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetAgentPool request failed for agent pool "
              + agentPoolId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END storagetransfer_proto_storagetransferservice_agentpool_get]