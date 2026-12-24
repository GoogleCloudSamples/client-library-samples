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

// [START storage_v2_storagecontrol_managedfolders_list]
import com.google.storage.control.v2.ManagedFolder;
import com.google.storage.control.v2.StorageControlClient;

public class ListManagedFolders {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String bucketId = "example-bucket-id";
    listManagedFolders(projectId, bucketId);
  }

  public static void listManagedFolders(String projectId, String bucketId) throws Exception {
    // Initialize the storage control client using Application Default Credentials (ADC).
    try (StorageControlClient client = StorageControlClient.create()) {
      String parent = String.format("projects/_/buckets/%s", bucketId);

      for (ManagedFolder managedFolder : client.listManagedFolders(parent).iterateAll()) {
        System.out.println("Managed folder: " + managedFolder.getName());
      }
    }
  }
}
// [END storage_v2_storagecontrol_managedfolders_list]