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

// [START container_v1_clustermanager_check_autopilot_compatibility]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.AutopilotCompatibilityIssue;
import com.google.container.v1.CheckAutopilotCompatibilityRequest;
import com.google.container.v1.CheckAutopilotCompatibilityResponse;
import java.io.IOException;

public class CheckAutopilotCompatibility {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    checkAutopilotCompatibility(projectId, locationId, clusterId);
  }

  /** Checks whether a Standard GKE cluster is compatible with Autopilot mode. */
  public static void checkAutopilotCompatibility(
      String projectId, String locationId, String clusterId) throws IOException {
    // Initialize client that will be closed automatically after use.
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      CheckAutopilotCompatibilityRequest request =
          CheckAutopilotCompatibilityRequest.newBuilder().setName(name).build();

      CheckAutopilotCompatibilityResponse response = client.checkAutopilotCompatibility(request);

      System.out.printf("Summary: %s%n", response.getSummary());
      if (response.getIssuesList().isEmpty()) {
        System.out.println("The cluster is compatible with Autopilot.");
      } else {
        System.out.printf(
            "Found %d Autopilot compatibility issue(s):%n", response.getIssuesCount());
        for (AutopilotCompatibilityIssue issue : response.getIssuesList()) {
          System.out.printf(
              "- Constraint type: %s%n  Description: %s%n",
              issue.getConstraintType(), issue.getDescription());
        }
      }
    }
  }
}
// [END container_v1_clustermanager_check_autopilot_compatibility]