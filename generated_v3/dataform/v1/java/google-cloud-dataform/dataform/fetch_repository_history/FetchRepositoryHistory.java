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

// [START dataform_v1_dataform_fetch_repository_history]
import com.google.cloud.dataform.v1.CommitLogEntry;
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.FetchRepositoryHistoryRequest;
import com.google.cloud.dataform.v1.RepositoryName;
import java.io.IOException;

public class FetchRepositoryHistory {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    fetchRepositoryHistory(projectId, locationId, repositoryId);
  }

  public static void fetchRepositoryHistory(
      String projectId, String locationId, String repositoryId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DataformClient client = DataformClient.create()) {
      String name = RepositoryName.of(projectId, locationId, repositoryId).toString();

      FetchRepositoryHistoryRequest request =
          FetchRepositoryHistoryRequest.newBuilder().setName(name).build();

      for (CommitLogEntry commit : client.fetchRepositoryHistory(request).iterateAll()) {
        System.out.println("Commit SHA: " + commit.getCommitSha());
        System.out.println("Commit message: " + commit.getCommitMessage());
      }
    }
  }
}
// [END dataform_v1_dataform_fetch_repository_history]