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

package com.google.cloud.filestore.v1;

// [START file_v1_cloudfilestoremanager_snapshot_create]
import com.google.cloud.filestore.v1.CloudFilestoreManagerClient;
import com.google.cloud.filestore.v1.Snapshot;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateSnapshot {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    String snapshotId = "example-snapshot-id";
    createSnapshot(projectId, locationId, instanceId, snapshotId);
  }

  public static void createSnapshot(
      String projectId, String locationId, String instanceId, String snapshotId)
      throws IOException, ExecutionException, InterruptedException {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId);
      Snapshot snapshot =
          Snapshot.newBuilder()
              .setDescription("Snapshot created for sample demonstration")
              .build();

      // Initiate the snapshot creation long-running operation and wait for completion.
      Snapshot response = client.createSnapshotAsync(parent, snapshot, snapshotId).get();
      System.out.println("Snapshot created: " + response.getName());
    }
  }
}
// [END file_v1_cloudfilestoremanager_snapshot_create]