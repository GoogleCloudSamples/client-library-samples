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

// [START container_v1beta1_clustermanager_fetch_node_pool_upgrade_info]
import com.google.cloud.container.v1beta1.ClusterManagerClient;
import com.google.container.v1beta1.FetchNodePoolUpgradeInfoRequest;
import com.google.container.v1beta1.NodePoolUpgradeInfo;
import java.io.IOException;

public class FetchNodePoolUpgradeInfo {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    String nodePoolId = "example-node-pool-id";
    fetchNodePoolUpgradeInfo(projectId, locationId, clusterId, nodePoolId);
  }

  public static void fetchNodePoolUpgradeInfo(
      String projectId, String locationId, String clusterId, String nodePoolId)
      throws IOException {
    // Initialize client that will be closed when the block exits.
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/clusters/%s/nodePools/%s",
              projectId, locationId, clusterId, nodePoolId);

      FetchNodePoolUpgradeInfoRequest request =
          FetchNodePoolUpgradeInfoRequest.newBuilder().setName(name).build();

      NodePoolUpgradeInfo response = client.fetchNodePoolUpgradeInfo(request);

      System.out.println("Auto upgrade status: " + response.getAutoUpgradeStatusList());
      System.out.println("Minor target version: " + response.getMinorTargetVersion());
      System.out.println("Patch target version: " + response.getPatchTargetVersion());
    }
  }
}
// [END container_v1beta1_clustermanager_fetch_node_pool_upgrade_info]