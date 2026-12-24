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

// [START netapp_v1_netapp_volume_create]
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.Protocols;
import com.google.cloud.netapp.v1.Volume;

public class CreateVolume {

  public static void main(String[] args) throws Exception {
    String volumeId = "example-volume-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String storagePoolId = "example-storage-pool-id";
    createVolume(volumeId, projectId, locationId, storagePoolId);
  }

  public static void createVolume(
      String volumeId, String projectId, String locationId, String storagePoolId)
      throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String poolId =
          storagePoolId.contains("/storagePools/")
              ? storagePoolId.substring(storagePoolId.lastIndexOf('/') + 1)
              : storagePoolId;
      Volume volume =
          Volume.newBuilder()
              .setShareName(volumeId)
              .setStoragePool(poolId)
              .setCapacityGib(100)
              .addProtocols(Protocols.NFSV3)
              .build();

      // CreateVolume is a long-running operation; wait for it to complete.
      Volume response = client.createVolumeAsync(parent, volume, volumeId).get();
      System.out.println("Created volume: " + response.getName());
    }
  }
}
// [END netapp_v1_netapp_volume_create]