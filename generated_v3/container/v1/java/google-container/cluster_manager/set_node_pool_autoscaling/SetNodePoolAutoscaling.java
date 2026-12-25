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

package com.google.cloud.container.v1;

// [START container_v1_clustermanager_set_node_pool_autoscaling]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.NodePoolAutoscaling;
import com.google.container.v1.Operation;
import com.google.container.v1.SetNodePoolAutoscalingRequest;
import java.io.IOException;

public class SetNodePoolAutoscaling {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String nodePoolId = "example-node_pool_id";
    setNodePoolAutoscaling(projectId, locationId, clusterId, nodePoolId);
  }

  public static void setNodePoolAutoscaling(
      String projectId, String locationId, String clusterId, String nodePoolId) throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      NodePoolAutoscaling autoscaling =
          NodePoolAutoscaling.newBuilder()
              .setEnabled(true)
              .setMinNodeCount(1)
              .setMaxNodeCount(5)
              .build();
      String name =
          String.format(
              "projects/%s/locations/%s/clusters/%s/nodePools/%s",
              projectId, locationId, clusterId, nodePoolId);

      SetNodePoolAutoscalingRequest request =
          SetNodePoolAutoscalingRequest.newBuilder()
              .setName(name)
              .setAutoscaling(autoscaling)
              .build();

      Operation response = client.setNodePoolAutoscaling(request);
      System.out.println("Operation name: " + response.getName());
      System.out.println("Operation status: " + response.getStatus());
    }
  }
}
// [END container_v1_clustermanager_set_node_pool_autoscaling]