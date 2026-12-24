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

package com.google.cloud.file.v1beta1;

// [START file_v1beta1_cloudfilestoremanager_revert_instance]
import com.google.cloud.filestore.v1beta1.CloudFilestoreManagerClient;
import com.google.cloud.filestore.v1beta1.Instance;
import com.google.cloud.filestore.v1beta1.RevertInstanceRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class RevertInstance {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    String targetSnapshotId = "example-target-snapshot-id";
    revertInstance(projectId, locationId, instanceId, targetSnapshotId);
  }

  public static void revertInstance(
      String projectId, String locationId, String instanceId, String targetSnapshotId)
      throws IOException, ExecutionException, InterruptedException {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId);

      RevertInstanceRequest request =
          RevertInstanceRequest.newBuilder()
              .setName(name)
              .setTargetSnapshotId(targetSnapshotId)
              .build();

      // Long-running operation: wait for the instance revert operation to complete.
      Instance instance = client.revertInstanceAsync(request).get();
      System.out.printf("Reverted instance name: %s%n", instance.getName());
      System.out.printf("Instance state: %s%n", instance.getState());
    }
  }
}
// [END file_v1beta1_cloudfilestoremanager_revert_instance]