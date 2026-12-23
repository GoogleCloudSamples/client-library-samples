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

package com.google.cloud.dataproc.v1;

// [START dataproc_v1_nodegroupcontroller_resize_node_group]
import com.google.cloud.dataproc.v1.NodeGroup;
import com.google.cloud.dataproc.v1.NodeGroupControllerClient;
import com.google.cloud.dataproc.v1.NodeGroupControllerSettings;
import com.google.cloud.dataproc.v1.NodeGroupName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ResizeNodeGroup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String regionId = "example-region_id";
    String clusterId = "example-cluster_id";
    String nodeGroupId = "example-node_group_id";
    resizeNodeGroup(projectId, regionId, clusterId, nodeGroupId);
  }

  public static void resizeNodeGroup(
      String projectId, String regionId, String clusterId, String nodeGroupId) throws Exception {
    // Dataproc operations require a regional endpoint.
    NodeGroupControllerSettings nodeGroupControllerSettings =
        NodeGroupControllerSettings.newBuilder()
            .setEndpoint(String.format("%s-dataproc.googleapis.com:443", regionId))
            .build();

    try (NodeGroupControllerClient client =
        NodeGroupControllerClient.create(nodeGroupControllerSettings)) {
      String name = NodeGroupName.format(projectId, regionId, clusterId, nodeGroupId);
      int size = 3;

      // ResizeNodeGroup is a long-running operation.
      NodeGroup response = client.resizeNodeGroupAsync(name, size).get();
      System.out.printf("Resized node group successfully: %s%n", response.getName());
    }
  }
}
// [END dataproc_v1_nodegroupcontroller_resize_node_group]