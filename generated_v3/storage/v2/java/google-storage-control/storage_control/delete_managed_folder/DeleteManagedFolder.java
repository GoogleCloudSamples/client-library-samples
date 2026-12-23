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

// [START storage_v2_storagecontrol_managedfolder_delete]
import com.google.storage.control.v2.StorageControlClient;

public class DeleteManagedFolder {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String bucketId = "example-bucket-id";
    String managedFolderId = "example-managed-folder-id";
    deleteManagedFolder(projectId, bucketId, managedFolderId);
  }

  public static void deleteManagedFolder(String projectId, String bucketId, String managedFolderId)
      throws Exception {
    try (StorageControlClient client = StorageControlClient.create()) {
      String name =
          String.format("projects/_/buckets/%s/managedFolders/%s", bucketId, managedFolderId);
      // Delete the managed folder. The folder must be empty before deletion.
      client.deleteManagedFolder(name);
      System.out.println("Deleted managed folder: " + name);
    }
  }
}
// [END storage_v2_storagecontrol_managedfolder_delete]