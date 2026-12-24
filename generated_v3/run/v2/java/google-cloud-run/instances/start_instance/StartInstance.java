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

package com.google.cloud.run.v2;

// [START run_v2_instances_start_instance]
import com.google.cloud.run.v2.Instance;
import com.google.cloud.run.v2.InstancesClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class StartInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    startInstance(projectId, locationId, instanceId);
  }

  public static void startInstance(String projectId, String locationId, String instanceId)
      throws Exception {
    try (InstancesClient client = InstancesClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId);

      // Wait for the long-running operation to complete.
      Instance response = client.startInstanceAsync(name).get(10, TimeUnit.MINUTES);
      System.out.println("Instance started: " + response.getName());
    }
  }
}
// [END run_v2_instances_start_instance]