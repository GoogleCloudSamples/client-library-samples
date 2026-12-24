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

package com.google.cloud.memorystore.v1beta;

// [START memorystore_v1beta_memorystore_finish_migration]
import com.google.cloud.memorystore.v1beta.FinishMigrationRequest;
import com.google.cloud.memorystore.v1beta.Instance;
import com.google.cloud.memorystore.v1beta.InstanceName;
import com.google.cloud.memorystore.v1beta.MemorystoreClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class FinishMigration {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String locationId = "us-central1";
    boolean force = true;
    finishMigration(projectId, instanceId, locationId, force);
  }

  public static void finishMigration(
      String projectId, String instanceId, String locationId, boolean force)
      throws IOException, ExecutionException, InterruptedException {
    try (MemorystoreClient client = MemorystoreClient.create()) {
      String name = InstanceName.of(projectId, locationId, instanceId).toString();
      FinishMigrationRequest request =
          FinishMigrationRequest.newBuilder()
              .setName(name)
              .setForce(force)
              .build();

      // FinishMigration is a long-running operation; wait for it to complete.
      Instance instance = client.finishMigrationAsync(request).get();
      System.out.println("Migration finished for instance: " + instance.getName());
    }
  }
}
// [END memorystore_v1beta_memorystore_finish_migration]