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

// [START storage_v2_storagecontrol_managedfolder_create]
import com.google.storage.control.v2.ManagedFolder;
import com.google.storage.control.v2.StorageControlClient;
import java.io.IOException;

public class CreateManagedFolder {

  public static void main(String[] args) throws IOException {
    String managedFolderId = "example-managed-folder/";
    String projectId = "example-project-id";
    String bucketId = "example-bucket-id";
    createManagedFolder(managedFolderId, projectId, bucketId);
  }

  public static void createManagedFolder(String managedFolderId, String projectId, String bucketId)
      throws IOException {
    try (StorageControlClient storageControlClient = StorageControlClient.create()) {
      // StorageControl resource names use "_" as the project segment.
      String parent = String.format("projects/_/buckets/%s", bucketId);
      // Create an empty managed folder object. The service derives the name field.
      ManagedFolder managedFolder = ManagedFolder.newBuilder().build();

      ManagedFolder response =
          storageControlClient.createManagedFolder(parent, managedFolder, managedFolderId);
      System.out.println("Created managed folder: " + response.getName());
    }
  }
}
// [END storage_v2_storagecontrol_managedfolder_create]