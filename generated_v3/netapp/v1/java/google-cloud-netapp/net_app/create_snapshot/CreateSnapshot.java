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

package com.google.cloud.netapp.v1;

// [START netapp_v1_netapp_snapshot_create]
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.Snapshot;

public class CreateSnapshot {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String volumeId = "example-volume_id";
    String snapshotId = "example-snapshot_id";
    createSnapshot(projectId, locationId, volumeId, snapshotId);
  }

  /**
   * Creates a snapshot of an existing NetApp volume and waits for the operation to complete.
   */
  public static void createSnapshot(
      String projectId, String locationId, String volumeId, String snapshotId) throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/volumes/%s", projectId, locationId, volumeId);
      Snapshot snapshot =
          Snapshot.newBuilder()
              .setDescription("Example snapshot")
              .build();

      // CreateSnapshot is a long-running operation; wait for completion.
      Snapshot response = client.createSnapshotAsync(parent, snapshot, snapshotId).get();
      System.out.println("Snapshot created: " + response.getName());
      System.out.println("Create Time: " + response.getCreateTime());
      System.out.println("Description: " + response.getDescription());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END netapp_v1_netapp_snapshot_create]