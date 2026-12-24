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

package com.google.cloud.file.v1;

// [START file_v1_cloudfilestoremanager_revert_instance]
import com.google.cloud.filestore.v1.CloudFilestoreManagerClient;
import com.google.cloud.filestore.v1.Instance;
import com.google.cloud.filestore.v1.InstanceName;
import com.google.cloud.filestore.v1.RevertInstanceRequest;

public class RevertInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    String targetSnapshotId = "example-target-snapshot-id";
    revertInstance(projectId, locationId, instanceId, targetSnapshotId);
  }

  public static void revertInstance(
      String projectId, String locationId, String instanceId, String targetSnapshotId)
      throws Exception {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String name = InstanceName.of(projectId, locationId, instanceId).toString();
      RevertInstanceRequest request =
          RevertInstanceRequest.newBuilder()
              .setName(name)
              .setTargetSnapshotId(targetSnapshotId)
              .build();

      // Wait for the long-running operation to complete.
      Instance instance = client.revertInstanceAsync(request).get();
      System.out.println("Reverted instance: " + instance.getName());
    }
  }
}
// [END file_v1_cloudfilestoremanager_revert_instance]