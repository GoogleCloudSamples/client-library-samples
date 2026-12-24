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

// [START netapp_v1_netapp_volume_update]
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.Volume;
import com.google.cloud.netapp.v1.VolumeName;
import com.google.protobuf.FieldMask;

public class UpdateVolume {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String volumeId = "example-volume-id";
    updateVolume(projectId, locationId, volumeId);
  }

  public static void updateVolume(String projectId, String locationId, String volumeId)
      throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      Volume volume =
          Volume.newBuilder()
              .setName(VolumeName.of(projectId, locationId, volumeId).toString())
              .setDescription("Updated description for the volume.")
              .build();

      Volume response = client.updateVolumeAsync(volume, updateMask).get();
      System.out.println("Volume updated: " + response.getName());
    }
  }
}
// [END netapp_v1_netapp_volume_update]