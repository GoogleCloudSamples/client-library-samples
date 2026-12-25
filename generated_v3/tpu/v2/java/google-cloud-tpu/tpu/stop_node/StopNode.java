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

// [START tpu_v2_tpu_stop_node]
import com.google.cloud.tpu.v2.Node;
import com.google.cloud.tpu.v2.NodeName;
import com.google.cloud.tpu.v2.StopNodeRequest;
import com.google.cloud.tpu.v2.TpuClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class StopNode {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String nodeId = "example-node_id";
    stopNode(projectId, locationId, nodeId);
  }

  /** Stops a single Cloud TPU node and waits for the operation to complete. */
  public static void stopNode(String projectId, String locationId, String nodeId) throws Exception {
    try (TpuClient client = TpuClient.create()) {
      String name = NodeName.of(projectId, locationId, nodeId).toString();
      StopNodeRequest request = StopNodeRequest.newBuilder()
          .setName(name)
          .build();

      // StopNode triggers a long-running operation that stops the TPU instance
      Node response = client.stopNodeAsync(request).get(10, TimeUnit.MINUTES);
      System.out.println("TPU node stopped: " + response.getName());
      System.out.println("Node state: " + response.getState());
    }
  }
}
// [END tpu_v2_tpu_stop_node]