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

// [START memorystore_v1_memorystore_backup_instance]
import com.google.cloud.memorystore.v1.BackupInstanceRequest;
import com.google.cloud.memorystore.v1.Instance;
import com.google.cloud.memorystore.v1.InstanceName;
import com.google.cloud.memorystore.v1.MemorystoreClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class BackupInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    backupInstance(projectId, locationId, instanceId);
  }

  public static void backupInstance(String projectId, String locationId, String instanceId)
      throws Exception {
    try (MemorystoreClient client = MemorystoreClient.create()) {
      String name = InstanceName.of(projectId, locationId, instanceId).toString();
      BackupInstanceRequest request = BackupInstanceRequest.newBuilder().setName(name).build();

      Instance response = client.backupInstanceAsync(request).get();
      System.out.println("Backup completed for instance: " + response.getName());
    }
  }
}
// [END memorystore_v1_memorystore_backup_instance]