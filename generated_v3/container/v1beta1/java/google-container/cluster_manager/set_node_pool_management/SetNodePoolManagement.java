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

package com.google.cloud.container.v1beta1;

// [START container_v1beta1_clustermanager_set_node_pool_management]
import com.google.cloud.container.v1beta1.ClusterManagerClient;
import com.google.container.v1beta1.NodeManagement;
import com.google.container.v1beta1.Operation;
import com.google.container.v1beta1.SetNodePoolManagementRequest;

public class SetNodePoolManagement {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String nodePoolId = "example-node_pool_id";
    setNodePoolManagement(projectId, locationId, clusterId, nodePoolId);
  }

  public static void setNodePoolManagement(
      String projectId, String locationId, String clusterId, String nodePoolId) throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      NodeManagement management =
          NodeManagement.newBuilder().setAutoRepair(true).setAutoUpgrade(true).build();
      String name =
          String.format(
              "projects/%s/locations/%s/clusters/%s/nodePools/%s",
              projectId, locationId, clusterId, nodePoolId);

      SetNodePoolManagementRequest request =
          SetNodePoolManagementRequest.newBuilder()
              .setName(name)
              .setManagement(management)
              .build();

      Operation response = client.setNodePoolManagement(request);
      System.out.println("Operation initiated: " + response.getName());
      System.out.println("Operation status: " + response.getStatus());
    }
  }
}
// [END container_v1beta1_clustermanager_set_node_pool_management]