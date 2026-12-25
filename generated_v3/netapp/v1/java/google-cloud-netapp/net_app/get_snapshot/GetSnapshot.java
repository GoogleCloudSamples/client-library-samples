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

// [START netapp_v1_netapp_snapshot_get]
import com.google.cloud.netapp.v1.GetSnapshotRequest;
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.Snapshot;
import com.google.cloud.netapp.v1.SnapshotName;

public class GetSnapshot {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String volumeId = "example-volume_id";
    String snapshotId = "example-snapshot_id";
    getSnapshot(projectId, locationId, volumeId, snapshotId);
  }

  public static void getSnapshot(
      String projectId, String locationId, String volumeId, String snapshotId) throws Exception {
    // Initialize client that will be closed when the block terminates.
    try (NetAppClient client = NetAppClient.create()) {
      String name = SnapshotName.of(projectId, locationId, volumeId, snapshotId).toString();
      GetSnapshotRequest request = GetSnapshotRequest.newBuilder().setName(name).build();

      Snapshot response = client.getSnapshot(request);
      System.out.println("Snapshot Name: " + response.getName());
      System.out.println("Snapshot State: " + response.getState());
      System.out.println("Snapshot Description: " + response.getDescription());
    }
  }
}
// [END netapp_v1_netapp_snapshot_get]