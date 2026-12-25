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

package com.google.cloud.storage.v2;

// [START storage_v2_storagecontrol_storagelayout_get]
import com.google.storage.control.v2.StorageControlClient;
import com.google.storage.control.v2.StorageLayout;
import com.google.storage.control.v2.StorageLayoutName;
import java.io.IOException;

public class GetStorageLayout {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String bucketId = "example-bucket-id";
    getStorageLayout(projectId, bucketId);
  }

  public static void getStorageLayout(String projectId, String bucketId) throws IOException {
    try (StorageControlClient storageControlClient = StorageControlClient.create()) {
      String name = StorageLayoutName.format("_", bucketId);
      StorageLayout storageLayout = storageControlClient.getStorageLayout(name);

      System.out.println("Storage layout name: " + storageLayout.getName());
      System.out.println("Location: " + storageLayout.getLocation());
      System.out.println("Location type: " + storageLayout.getLocationType());
    }
  }
}
// [END storage_v2_storagecontrol_storagelayout_get]