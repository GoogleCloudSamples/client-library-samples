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

package com.google.cloud.tpu.v2;

// [START tpu_v2_tpu_start_node]
import com.google.cloud.tpu.v2.Node;
import com.google.cloud.tpu.v2.NodeName;
import com.google.cloud.tpu.v2.StartNodeRequest;
import com.google.cloud.tpu.v2.TpuClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class StartNode {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1-a";
    String nodeId = "example-node-id";
    startNode(projectId, locationId, nodeId);
  }

  public static void startNode(String projectId, String locationId, String nodeId)
      throws Exception {
    try (TpuClient client = TpuClient.create()) {
      String name = NodeName.of(projectId, locationId, nodeId).toString();
      StartNodeRequest request = StartNodeRequest.newBuilder().setName(name).build();

      // StartNode initiates a long-running operation; wait for it to complete.
      Node response = client.startNodeAsync(request).get();
      System.out.println("TPU node started: " + response.getName());
      System.out.println("Node state: " + response.getState());
    }
  }
}
// [END tpu_v2_tpu_start_node]