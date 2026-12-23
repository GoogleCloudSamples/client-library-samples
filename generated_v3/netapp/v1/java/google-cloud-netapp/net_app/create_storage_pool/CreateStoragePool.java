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

// [START netapp_v1_netapp_storagepool_create]
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.ServiceLevel;
import com.google.cloud.netapp.v1.StoragePool;

public class CreateStoragePool {

  public static void main(String[] args) throws Exception {
    String storagePoolId = "example-storage_pool_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String networkId = "example-network_id";
    createStoragePool(storagePoolId, projectId, locationId, networkId);
  }

  public static void createStoragePool(
      String storagePoolId, String projectId, String locationId, String networkId)
      throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String network = String.format("projects/%s/global/networks/%s", projectId, networkId);

      StoragePool storagePool =
          StoragePool.newBuilder()
              .setServiceLevel(ServiceLevel.PREMIUM)
              .setCapacityGib(2048L)
              .setNetwork(network)
              .build();

      // Initiate the operation and wait for the storage pool creation to complete
      StoragePool response =
          client.createStoragePoolAsync(parent, storagePool, storagePoolId).get();

      System.out.println("Storage pool created: " + response.getName());
    }
  }
}
// [END netapp_v1_netapp_storagepool_create]