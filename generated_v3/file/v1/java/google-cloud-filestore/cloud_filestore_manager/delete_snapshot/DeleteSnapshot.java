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

// [START file_v1_cloudfilestoremanager_snapshot_delete]
import com.google.cloud.filestore.v1.CloudFilestoreManagerClient;
import com.google.cloud.filestore.v1.DeleteSnapshotRequest;
import com.google.cloud.filestore.v1.SnapshotName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeleteSnapshot {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String locationId = "us-central1-c";
    String instanceId = "example-instance-id";
    String snapshotId = "example-snapshot-id";
    deleteSnapshot(projectId, locationId, instanceId, snapshotId);
  }

  public static void deleteSnapshot(
      String projectId, String locationId, String instanceId, String snapshotId)
      throws IOException, ExecutionException, InterruptedException {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String name = SnapshotName.of(projectId, locationId, instanceId, snapshotId).toString();
      DeleteSnapshotRequest request = DeleteSnapshotRequest.newBuilder().setName(name).build();

      // DeleteSnapshot is a long-running operation; wait for it to complete.
      client.deleteSnapshotAsync(request).get();
      System.out.printf("Deleted snapshot: %s%n", name);
    }
  }
}
// [END file_v1_cloudfilestoremanager_snapshot_delete]