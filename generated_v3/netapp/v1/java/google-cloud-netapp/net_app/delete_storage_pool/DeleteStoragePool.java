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

// [START netapp_v1_netapp_storagepool_delete]
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.StoragePoolName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteStoragePool {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String storagePoolId = "example-storage_pool_id";
    deleteStoragePool(projectId, locationId, storagePoolId);
  }

  public static void deleteStoragePool(String projectId, String locationId, String storagePoolId)
      throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      String name = StoragePoolName.format(projectId, locationId, storagePoolId);
      // DeleteStoragePool is a long-running operation. Calling get() waits for it to complete.
      client.deleteStoragePoolAsync(name).get();
      System.out.println("Deleted storage pool: " + name);
    }
  }
}
// [END netapp_v1_netapp_storagepool_delete]