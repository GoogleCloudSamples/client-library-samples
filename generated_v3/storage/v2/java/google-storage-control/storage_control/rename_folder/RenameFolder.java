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

// [START storage_v2_storagecontrol_rename_folder]
import com.google.storage.control.v2.Folder;
import com.google.storage.control.v2.FolderName;
import com.google.storage.control.v2.StorageControlClient;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

public class RenameFolder {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String bucketId = "example-bucket-id";
    String folderId = "example-folder-id";
    String destinationFolderId = "example-destination-folder-id";
    renameFolder(projectId, bucketId, folderId, destinationFolderId);
  }

  /**
   * Renames an existing folder in a Cloud Storage bucket with hierarchical namespace enabled.
   */
  public static void renameFolder(
      String projectId, String bucketId, String folderId, String destinationFolderId)
      throws Exception {
    try (StorageControlClient client = StorageControlClient.create()) {
      String name = FolderName.of("_", bucketId, folderId).toString();

      // RenameFolder is a long-running operation; wait for the operation to complete.
      Folder renamedFolder =
          client.renameFolderAsync(name, destinationFolderId).get(300, TimeUnit.SECONDS);
      System.out.println("Resource ID: " + renamedFolder.getName());
      if (renamedFolder.hasCreateTime()) {
        Instant createTime =
            Instant.ofEpochSecond(
                renamedFolder.getCreateTime().getSeconds(),
                renamedFolder.getCreateTime().getNanos());
        System.out.println("Creation Date: " + createTime);
      }
      System.out.println("Metageneration: " + renamedFolder.getMetageneration());
      if (renamedFolder.hasUpdateTime()) {
        Instant updateTime =
            Instant.ofEpochSecond(
                renamedFolder.getUpdateTime().getSeconds(),
                renamedFolder.getUpdateTime().getNanos());
        System.out.println("Update Time: " + updateTime);
      }
    }
  }
}
// [END storage_v2_storagecontrol_rename_folder]