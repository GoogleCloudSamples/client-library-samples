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

// [START tpu_v2_tpu_node_delete]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.tpu.v2.NodeName;
import com.google.cloud.tpu.v2.TpuClient;
import com.google.cloud.tpu.v2.TpuSettings;
import java.time.Duration;

public class DeleteNode {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String nodeId = "example-node_id";
    deleteNode(projectId, locationId, nodeId);
  }

  public static void deleteNode(String projectId, String locationId, String nodeId) throws Exception {
    OperationTimedPollAlgorithm pollAlgorithm =
        OperationTimedPollAlgorithm.create(
            RetrySettings.newBuilder()
                .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                .setRetryDelayMultiplier(1.5)
                .setMaxRetryDelayDuration(Duration.ofSeconds(30))
                .setInitialRpcTimeoutDuration(Duration.ofSeconds(30))
                .setRpcTimeoutMultiplier(1.0)
                .setMaxRpcTimeoutDuration(Duration.ofSeconds(30))
                .setTotalTimeoutDuration(Duration.ofMinutes(15))
                .build());

    TpuSettings.Builder settingsBuilder = TpuSettings.newBuilder();
    settingsBuilder.deleteNodeOperationSettings().setPollingAlgorithm(pollAlgorithm);

    try (TpuClient client = TpuClient.create(settingsBuilder.build())) {
      String name = NodeName.of(projectId, locationId, nodeId).toString();

      // DeleteNode is a long-running operation; wait for it to complete.
      client.deleteNodeAsync(name).get();
      System.out.println("Deleted TPU node: " + name);
    }
  }
}
// [END tpu_v2_tpu_node_delete]