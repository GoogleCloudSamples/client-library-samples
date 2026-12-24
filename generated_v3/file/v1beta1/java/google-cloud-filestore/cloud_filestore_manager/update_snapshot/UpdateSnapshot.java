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

// [START file_v1beta1_cloudfilestoremanager_snapshot_update]
import com.google.cloud.filestore.v1beta1.CloudFilestoreManagerClient;
import com.google.cloud.filestore.v1beta1.Snapshot;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateSnapshot {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    String snapshotId = "example-snapshot-id";
    updateSnapshot(projectId, locationId, instanceId, snapshotId);
  }

  public static void updateSnapshot(
      String projectId, String locationId, String instanceId, String snapshotId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    // Initialize the Filestore client with Application Default Credentials
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String snapshotName =
          String.format(
              "projects/%s/locations/%s/instances/%s/snapshots/%s",
              projectId, locationId, instanceId, snapshotId);

      Snapshot snapshot =
          Snapshot.newBuilder()
              .setName(snapshotName)
              .setDescription("Updated snapshot description")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Update the snapshot and wait for the long-running operation to complete
      Snapshot response = client.updateSnapshotAsync(snapshot, updateMask).get(3, TimeUnit.MINUTES);

      System.out.println("Snapshot updated: " + response.getName());
    }
  }
}
// [END file_v1beta1_cloudfilestoremanager_snapshot_update]