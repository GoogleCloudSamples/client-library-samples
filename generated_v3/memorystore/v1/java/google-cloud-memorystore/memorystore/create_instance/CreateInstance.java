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

package com.google.cloud.memorystore.v1;

// [START memorystore_v1_memorystore_instance_create]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.memorystore.v1.Instance;
import com.google.cloud.memorystore.v1.MemorystoreClient;
import com.google.cloud.memorystore.v1.MemorystoreSettings;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.ExecutionException;

public class CreateInstance {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    if (args.length >= 3) {
      projectId = args[0];
      locationId = args[1];
      instanceId = args[2];
    }
    createInstance(projectId, locationId, instanceId);
  }

  public static void createInstance(String projectId, String locationId, String instanceId)
      throws IOException, ExecutionException, InterruptedException {
    MemorystoreSettings.Builder settingsBuilder = MemorystoreSettings.newBuilder();
    settingsBuilder
        .createInstanceOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                    .setTotalTimeoutDuration(Duration.ofMinutes(20))
                    .build()));
    try (MemorystoreClient client = MemorystoreClient.create(settingsBuilder.build())) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      Instance instance =
          Instance.newBuilder()
              .setShardCount(1)
              .setNodeType(Instance.NodeType.SHARED_CORE_NANO)
              .build();

      Instance response = client.createInstanceAsync(parent, instance, instanceId).get();
      System.out.println("Created instance: " + response.getName());
    }
  }
}
// [END memorystore_v1_memorystore_instance_create]