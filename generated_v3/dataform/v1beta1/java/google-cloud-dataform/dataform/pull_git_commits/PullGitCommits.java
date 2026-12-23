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

package com.google.cloud.dataform.v1beta1;

// [START dataform_v1beta1_dataform_pull_git_commits]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataform.v1beta1.CommitAuthor;
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.PullGitCommitsRequest;
import com.google.cloud.dataform.v1beta1.WorkspaceName;
import java.io.IOException;

public class PullGitCommits {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String workspaceId = "example-workspace-id";
    pullGitCommits(projectId, locationId, repositoryId, workspaceId);
  }

  public static void pullGitCommits(
      String projectId, String locationId, String repositoryId, String workspaceId)
      throws Exception {
    // Initialize the Dataform client with Application Default Credentials
    try (DataformClient client = DataformClient.create()) {
      String name =
          WorkspaceName.of(projectId, locationId, repositoryId, workspaceId).toString();
      CommitAuthor author =
          CommitAuthor.newBuilder()
              .setName("Dataform Sample User")
              .setEmailAddress("noreply@google.com")
              .build();

      PullGitCommitsRequest request =
          PullGitCommitsRequest.newBuilder()
              .setName(name)
              .setAuthor(author)
              .build();

      client.pullGitCommits(request);
      System.out.println("Pulled Git commits successfully for workspace: " + name);
    } catch (ApiException e) {
      System.err.println(
          "Error: PullGitCommits request failed for workspace "
              + workspaceId
              + " in repository "
              + repositoryId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataform_v1beta1_dataform_pull_git_commits]