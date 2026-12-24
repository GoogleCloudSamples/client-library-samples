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

// [START dataform_v1_dataform_teamfoldertree_delete]
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.DeleteTeamFolderTreeRequest;
import java.util.concurrent.TimeUnit;

public class DeleteTeamFolderTree {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String teamFolderId = "example-team-folder-id";
    boolean force = true;
    deleteTeamFolderTree(projectId, locationId, teamFolderId, force);
  }

  public static void deleteTeamFolderTree(
      String projectId, String locationId, String teamFolderId, boolean force) throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/teamFolders/%s", projectId, locationId, teamFolderId);

      DeleteTeamFolderTreeRequest request =
          DeleteTeamFolderTreeRequest.newBuilder().setName(name).setForce(force).build();

      // DeleteTeamFolderTree is a long-running operation; wait for completion.
      client.deleteTeamFolderTreeAsync(request).get(300, TimeUnit.SECONDS);
      System.out.println("Deleted team folder tree: " + name);
    }
  }

  public static void deleteTeamFolderTree(
      String projectId, String locationId, String teamFolderId, String force) throws Exception {
    deleteTeamFolderTree(projectId, locationId, teamFolderId, Boolean.parseBoolean(force));
  }
}
// [END dataform_v1_dataform_teamfoldertree_delete]