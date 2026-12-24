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

// [START container_v1_clustermanager_set_logging_service]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.Operation;
import com.google.container.v1.SetLoggingServiceRequest;
import java.io.IOException;

public class SetLoggingService {

  public static void main(String[] args) throws Exception {
    // Update these variables before running the sample.
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";

    setLoggingService(projectId, locationId, clusterId);
  }

  // Updates the logging service for a specified Google Kubernetes Engine cluster.
  public static void setLoggingService(String projectId, String locationId, String clusterId)
      throws IOException {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String loggingService = "logging.googleapis.com/kubernetes";
      String name =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      SetLoggingServiceRequest request =
          SetLoggingServiceRequest.newBuilder()
              .setName(name)
              .setLoggingService(loggingService)
              .build();

      Operation response = client.setLoggingService(request);
      System.out.println("Operation initiated: " + response.getName());
      System.out.println("Status: " + response.getStatus());
    }
  }
}
// [END container_v1_clustermanager_set_logging_service]