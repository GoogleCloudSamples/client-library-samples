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

// [START netapp_v1_netapp_volume_get]
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.Volume;
import com.google.cloud.netapp.v1.VolumeName;
import java.io.IOException;

public class GetVolume {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String volumeId = "example-volume-id";
    getVolume(projectId, locationId, volumeId);
  }

  /**
   * Retrieves details of a NetApp volume.
   */
  public static void getVolume(String projectId, String locationId, String volumeId)
      throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      String name = VolumeName.of(projectId, locationId, volumeId).toString();
      Volume volume = client.getVolume(name);

      System.out.println("Volume Name: " + volume.getName());
      System.out.println("Volume State: " + volume.getState());
      System.out.println("Capacity (GiB): " + volume.getCapacityGib());
      System.out.println("Share Name: " + volume.getShareName());
    }
  }
}
// [END netapp_v1_netapp_volume_get]