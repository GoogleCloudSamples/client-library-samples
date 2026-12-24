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

// [START container_v1_clustermanager_set_legacy_abac]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.Operation;
import com.google.container.v1.SetLegacyAbacRequest;

public class SetLegacyAbac {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    setLegacyAbac(projectId, locationId, clusterId);
  }

  public static void setLegacyAbac(String projectId, String locationId, String clusterId)
      throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      // Disable legacy ABAC to enforce Kubernetes Role-Based Access Control (RBAC).
      boolean enabled = false;
      String name =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      SetLegacyAbacRequest request =
          SetLegacyAbacRequest.newBuilder()
              .setName(name)
              .setEnabled(enabled)
              .build();

      Operation response = client.setLegacyAbac(request);
      System.out.printf("Operation name: %s%n", response.getName());
      System.out.printf("Operation status: %s%n", response.getStatus());
    }
  }
}
// [END container_v1_clustermanager_set_legacy_abac]