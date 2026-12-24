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

// [START dataform_v1beta1_dataform_fetch_file_diff]
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.FetchFileDiffRequest;
import com.google.cloud.dataform.v1beta1.FetchFileDiffResponse;
import com.google.cloud.dataform.v1beta1.WorkspaceName;
import java.io.IOException;

public class FetchFileDiff {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String workspaceId = "example-workspace-id";
    String path = "example-path";
    fetchFileDiff(projectId, locationId, repositoryId, workspaceId, path);
  }

  /** Fetches the diff for an uncommitted file in a Dataform workspace. */
  public static void fetchFileDiff(
      String projectId, String locationId, String repositoryId, String workspaceId, String path)
      throws IOException {
    try (DataformClient client = DataformClient.create()) {
      String workspace =
          WorkspaceName.of(projectId, locationId, repositoryId, workspaceId).toString();

      FetchFileDiffRequest request =
          FetchFileDiffRequest.newBuilder()
              .setWorkspace(workspace)
              .setPath(path)
              .build();

      FetchFileDiffResponse response = client.fetchFileDiff(request);
      System.out.println("File diff: " + response.getFormattedDiff());
    }
  }
}
// [END dataform_v1beta1_dataform_fetch_file_diff]