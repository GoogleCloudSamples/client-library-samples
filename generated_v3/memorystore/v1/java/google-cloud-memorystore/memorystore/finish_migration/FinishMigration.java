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

// [START memorystore_v1_memorystore_finish_migration]
import com.google.cloud.memorystore.v1.FinishMigrationRequest;
import com.google.cloud.memorystore.v1.Instance;
import com.google.cloud.memorystore.v1.InstanceName;
import com.google.cloud.memorystore.v1.MemorystoreClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class FinishMigration {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    boolean force = true;
    finishMigration(projectId, locationId, instanceId, force);
  }

  public static void finishMigration(
      String projectId, String locationId, String instanceId, String force)
      throws IOException, ExecutionException, InterruptedException {
    finishMigration(projectId, locationId, instanceId, Boolean.parseBoolean(force));
  }

  /**
   * Finalizes migration for a Memorystore instance and waits for the cutover to complete.
   */
  public static void finishMigration(
      String projectId, String locationId, String instanceId, boolean force)
      throws IOException, ExecutionException, InterruptedException {
    try (MemorystoreClient client = MemorystoreClient.create()) {
      String name = InstanceName.of(projectId, locationId, instanceId).toString();

      FinishMigrationRequest request =
          FinishMigrationRequest.newBuilder()
              .setName(name)
              .setForce(force)
              .build();

      // FinishMigration is a long-running operation; wait for the cutover to complete.
      Instance instance = client.finishMigrationAsync(request).get();
      System.out.printf("CreateTime: %s%n", instance.getCreateTime());
      System.out.printf("Name: %s%n", instance.getName());
      System.out.printf("State: %s%n", instance.getState());
    }
  }
}
// [END memorystore_v1_memorystore_finish_migration]