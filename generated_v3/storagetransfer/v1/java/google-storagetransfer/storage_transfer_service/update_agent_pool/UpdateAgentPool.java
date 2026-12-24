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

// [START storagetransfer_proto_storagetransferservice_agentpool_update]
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.FieldMask;
import com.google.storagetransfer.v1.proto.TransferTypes.AgentPool;
import java.io.IOException;

public class UpdateAgentPool {

  public static void main(String[] args) throws Exception {
    // TODO(developer): Replace these variables before running the sample.
    String projectId = "example-project-id";
    String agentPoolId = "example-agent-pool-id";
    updateAgentPool(projectId, agentPoolId);
  }

  // Updates the display name of an existing agent pool.
  public static void updateAgentPool(String projectId, String agentPoolId) throws Exception {
    try (StorageTransferServiceClient client = StorageTransferServiceClient.create()) {
      AgentPool agentPool =
          AgentPool.newBuilder()
              .setName(String.format("projects/%s/agentPools/%s", projectId, agentPoolId))
              .setDisplayName("Updated agent pool display name")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      AgentPool response = client.updateAgentPool(agentPool, updateMask);
      System.out.println("Updated agent pool: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateAgentPool request failed for agent pool "
              + agentPoolId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END storagetransfer_proto_storagetransferservice_agentpool_update]