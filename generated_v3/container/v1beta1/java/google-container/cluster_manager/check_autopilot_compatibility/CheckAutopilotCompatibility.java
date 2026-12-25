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

// [START container_v1beta1_clustermanager_check_autopilot_compatibility]
import com.google.cloud.container.v1beta1.ClusterManagerClient;
import com.google.container.v1beta1.AutopilotCompatibilityIssue;
import com.google.container.v1beta1.CheckAutopilotCompatibilityRequest;
import com.google.container.v1beta1.CheckAutopilotCompatibilityResponse;
import java.io.IOException;

public class CheckAutopilotCompatibility {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    checkAutopilotCompatibility(projectId, locationId, clusterId);
  }

  public static void checkAutopilotCompatibility(
      String projectId, String locationId, String clusterId) throws IOException {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      CheckAutopilotCompatibilityRequest request =
          CheckAutopilotCompatibilityRequest.newBuilder().setName(name).build();
      CheckAutopilotCompatibilityResponse response = client.checkAutopilotCompatibility(request);

      if (response.getIssuesList().isEmpty()) {
        System.out.println("Cluster is compatible with Autopilot.");
      } else {
        System.out.println("Autopilot compatibility issues found:");
        for (AutopilotCompatibilityIssue issue : response.getIssuesList()) {
          System.out.printf(" - %s: %s%n", issue.getConstraintType(), issue.getDescription());
        }
      }
    }
  }
}
// [END container_v1beta1_clustermanager_check_autopilot_compatibility]