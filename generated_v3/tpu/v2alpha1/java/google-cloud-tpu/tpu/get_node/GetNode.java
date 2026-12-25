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

// [START tpu_v2alpha1_tpu_node_get]
import com.google.cloud.tpu.v2alpha1.GetNodeRequest;
import com.google.cloud.tpu.v2alpha1.Node;
import com.google.cloud.tpu.v2alpha1.NodeName;
import com.google.cloud.tpu.v2alpha1.TpuClient;

public class GetNode {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String nodeId = "example-node_id";
    getNode(projectId, locationId, nodeId);
  }

  public static void getNode(String projectId, String locationId, String nodeId) throws Exception {
    try (TpuClient client = TpuClient.create()) {
      String name = NodeName.of(projectId, locationId, nodeId).toString();
      GetNodeRequest request = GetNodeRequest.newBuilder().setName(name).build();

      Node response = client.getNode(request);

      System.out.println("Node name: " + response.getName());
      System.out.println("State: " + response.getState());
      System.out.println("Accelerator type: " + response.getAcceleratorType());
    }
  }
}
// [END tpu_v2alpha1_tpu_node_get]