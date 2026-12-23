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

package com.google.cloud.dataform.v1;

// [START dataform_v1_dataform_foldertree_delete]
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.DeleteFolderTreeRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteFolderTree {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String folderId = "example-folder-id";
    deleteFolderTree(projectId, locationId, folderId);
  }

  /** Deletes a Dataform folder and all of its contents. */
  public static void deleteFolderTree(String projectId, String locationId, String folderId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (DataformClient client = DataformClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/folders/%s", projectId, locationId, folderId);

      DeleteFolderTreeRequest request =
          DeleteFolderTreeRequest.newBuilder()
              .setName(name)
              .build();

      // DeleteFolderTree is a long-running operation; wait for it to complete.
      client.deleteFolderTreeAsync(request).get(5, TimeUnit.MINUTES);
      System.out.printf("Deleted folder tree: %s%n", name);
    }
  }
}
// [END dataform_v1_dataform_foldertree_delete]