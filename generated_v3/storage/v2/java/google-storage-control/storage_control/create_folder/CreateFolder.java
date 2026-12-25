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

// [START storage_v2_storagecontrol_folder_create]
import com.google.storage.control.v2.Folder;
import com.google.storage.control.v2.StorageControlClient;
import java.io.IOException;

public class CreateFolder {

  public static void main(String[] args) throws IOException {
    String folderId = "example-folder-id/";
    String projectId = "example-project-id";
    String bucketId = "example-bucket-id";
    createFolder(folderId, projectId, bucketId);
  }

  public static void createFolder(String folderId, String projectId, String bucketId)
      throws IOException {
    try (StorageControlClient client = StorageControlClient.create()) {
      // The parent resource path identifies the target bucket for the folder.
      String parent = String.format("projects/_/buckets/%s", bucketId);
      // Initialize an empty Folder object; attributes are derived from parent and folderId.
      Folder folder = Folder.newBuilder().build();

      Folder response = client.createFolder(parent, folder, folderId);
      System.out.println("Created folder: " + response.getName());
    }
  }
}
// [END storage_v2_storagecontrol_folder_create]