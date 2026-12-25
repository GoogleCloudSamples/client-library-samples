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

// [START container_v1_clustermanager_start_ip_rotation]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.Operation;
import com.google.container.v1.StartIPRotationRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class StartIpRotation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    startIpRotation(projectId, locationId, clusterId);
  }

  public static void startIpRotation(String projectId, String locationId, String clusterId)
      throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      StartIPRotationRequest request =
          StartIPRotationRequest.newBuilder()
              .setName(name)
              .build();

      Operation response = client.startIPRotation(request);

      System.out.println("IP rotation initiated: " + response.getName());
      System.out.println("Operation status: " + response.getStatus());
    }
  }
}
// [END container_v1_clustermanager_start_ip_rotation]