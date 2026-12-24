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

package com.google.cloud.datafusion.v1;

// [START datafusion_v1_datafusion_restart_instance]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.datafusion.v1.DataFusionClient;
import com.google.cloud.datafusion.v1.Instance;
import com.google.cloud.datafusion.v1.InstanceName;
import com.google.cloud.datafusion.v1.OperationMetadata;
import com.google.cloud.datafusion.v1.RestartInstanceRequest;
import java.time.Instant;

public class RestartInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    restartInstance(projectId, locationId, instanceId);
  }

  /** Restarts a Cloud Data Fusion instance and waits for the operation to complete. */
  public static void restartInstance(String projectId, String locationId, String instanceId)
      throws Exception {
    // Initialize client that will be automatically closed after use
    try (DataFusionClient client = DataFusionClient.create()) {
      String name = InstanceName.of(projectId, locationId, instanceId).toString();
      RestartInstanceRequest request =
          RestartInstanceRequest.newBuilder()
              .setName(name)
              .build();

      // RestartInstance is a long-running operation; wait for execution to complete
      OperationFuture<Instance, OperationMetadata> future = client.restartInstanceAsync(request);
      Instance response = future.get();
      String createTime =
          response.hasCreateTime()
              ? Instant.ofEpochSecond(
                      response.getCreateTime().getSeconds(),
                      response.getCreateTime().getNanos())
                  .toString()
              : "";
      System.out.printf("Resource ID: %s%n", response.getName());
      System.out.printf("Display Name: %s%n", response.getDisplayName());
      System.out.printf("Creation Date: %s%n", createTime);
      System.out.printf("Service Endpoint: %s%n", response.getServiceEndpoint());
      System.out.printf("State: %s%n", response.getState());
      System.out.printf("Type: %s%n", response.getType());
    }
  }
}
// [END datafusion_v1_datafusion_restart_instance]