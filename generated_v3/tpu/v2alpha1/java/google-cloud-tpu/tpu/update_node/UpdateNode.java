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

package com.google.cloud.tpu.v2alpha1;

// [START tpu_v2alpha1_tpu_node_update]
import com.google.cloud.tpu.v2alpha1.Node;
import com.google.cloud.tpu.v2alpha1.TpuClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateNode {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String nodeId = "example-node_id";
    updateNode(projectId, locationId, nodeId);
  }

  public static void updateNode(String projectId, String locationId, String nodeId)
      throws Exception {
    try (TpuClient client = TpuClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      Node node =
          Node.newBuilder()
              .setName(
                  String.format("projects/%s/locations/%s/nodes/%s", projectId, locationId, nodeId))
              .setDescription("Updated TPU node description")
              .build();

      // Initiate the long-running operation and wait for completion
      Node response = client.updateNodeAsync(node, updateMask).get(5, TimeUnit.MINUTES);
      System.out.println("Updated TPU node: " + response.getName());
    }
  }
}
// [END tpu_v2alpha1_tpu_node_update]