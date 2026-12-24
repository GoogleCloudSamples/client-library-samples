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

// [START netapp_v1_netapp_snapshot_update]
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.Snapshot;
import com.google.cloud.netapp.v1.SnapshotName;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateSnapshot {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String volumeId = "example-volume_id";
    String snapshotId = "example-snapshot_id";
    updateSnapshot(projectId, locationId, volumeId, snapshotId);
  }

  public static void updateSnapshot(
      String projectId, String locationId, String volumeId, String snapshotId) throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      Snapshot snapshot =
          Snapshot.newBuilder()
              .setName(SnapshotName.of(projectId, locationId, volumeId, snapshotId).toString())
              .setDescription("Updated snapshot description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      Snapshot response = client.updateSnapshotAsync(snapshot, updateMask).get(10, TimeUnit.MINUTES);
      System.out.println("Updated snapshot: " + response.getName());
    }
  }
}
// [END netapp_v1_netapp_snapshot_update]