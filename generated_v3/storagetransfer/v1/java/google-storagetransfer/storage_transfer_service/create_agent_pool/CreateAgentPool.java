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

// [START storagetransfer_proto_storagetransferservice_agentpool_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.storagetransfer.v1.proto.StorageTransferServiceClient;
import com.google.storagetransfer.v1.proto.TransferTypes.AgentPool;
import java.io.IOException;

public class CreateAgentPool {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String agentPoolId = "example-agent-pool-id";
    createAgentPool(projectId, agentPoolId);
  }

  public static void createAgentPool(String projectId, String agentPoolId) throws IOException {
    try (StorageTransferServiceClient client = StorageTransferServiceClient.create()) {
      AgentPool agentPool =
          AgentPool.newBuilder().setDisplayName("example-agent-pool").build();

      AgentPool response = client.createAgentPool(projectId, agentPool, agentPoolId);
      System.out.println("Created agent pool: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println("Error: Verify that the ID is unique: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateAgentPool request failed for agent pool "
              + agentPoolId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END storagetransfer_proto_storagetransferservice_agentpool_create]