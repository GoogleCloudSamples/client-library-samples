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

// [START netapp_v1_netapp_revert_volume]
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.RevertVolumeRequest;
import com.google.cloud.netapp.v1.Volume;
import com.google.cloud.netapp.v1.VolumeName;

public class RevertVolume {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String volumeId = "example-volume-id";
    String snapshotId = "example-snapshot-id";
    revertVolume(projectId, locationId, volumeId, snapshotId);
  }

  public static void revertVolume(
      String projectId, String locationId, String volumeId, String snapshotId) throws Exception {
    // Initialize the client that will be used to send requests.
    try (NetAppClient client = NetAppClient.create()) {
      String name = VolumeName.of(projectId, locationId, volumeId).toString();

      RevertVolumeRequest request =
          RevertVolumeRequest.newBuilder()
              .setName(name)
              .setSnapshotId(snapshotId)
              .build();

      // Wait for the long-running operation to complete.
      Volume response = client.revertVolumeAsync(request).get();
      System.out.println("Reverted volume: " + response.getName());
      System.out.println("Volume state: " + response.getState());
    }
  }
}
// [END netapp_v1_netapp_revert_volume]