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

// [START container_v1beta1_clustermanager_nodepools_list]
import com.google.cloud.container.v1beta1.ClusterManagerClient;
import com.google.container.v1beta1.ListNodePoolsRequest;
import com.google.container.v1beta1.ListNodePoolsResponse;
import com.google.container.v1beta1.NodePool;
import java.io.IOException;

public class ListNodePools {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    listNodePools(projectId, locationId, clusterId);
  }

  public static void listNodePools(String projectId, String locationId, String clusterId)
      throws IOException {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);
      ListNodePoolsRequest request = ListNodePoolsRequest.newBuilder().setParent(parent).build();
      ListNodePoolsResponse response = client.listNodePools(request);

      for (NodePool nodePool : response.getNodePoolsList()) {
        System.out.println("Node pool name: " + nodePool.getName());
        System.out.println("Node pool status: " + nodePool.getStatus());
      }
    }
  }
}
// [END container_v1beta1_clustermanager_nodepools_list]