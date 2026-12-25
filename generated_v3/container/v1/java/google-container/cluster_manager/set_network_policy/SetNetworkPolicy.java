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

// [START container_v1_clustermanager_set_network_policy]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.NetworkPolicy;
import com.google.container.v1.Operation;
import com.google.container.v1.SetNetworkPolicyRequest;
import java.io.IOException;

public class SetNetworkPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    setNetworkPolicy(projectId, locationId, clusterId);
  }

  public static void setNetworkPolicy(String projectId, String locationId, String clusterId)
      throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String clusterName =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      NetworkPolicy networkPolicy =
          NetworkPolicy.newBuilder()
              .setEnabled(true)
              .setProvider(NetworkPolicy.Provider.CALICO)
              .build();

      SetNetworkPolicyRequest request =
          SetNetworkPolicyRequest.newBuilder()
              .setName(clusterName)
              .setNetworkPolicy(networkPolicy)
              .build();

      Operation response = client.setNetworkPolicy(request);
      System.out.printf("Network policy operation initiated: %s%n", response.getName());
    }
  }
}
// [END container_v1_clustermanager_set_network_policy]