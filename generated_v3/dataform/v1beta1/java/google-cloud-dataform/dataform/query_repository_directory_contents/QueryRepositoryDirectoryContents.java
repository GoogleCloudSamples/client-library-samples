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

// [START dataform_v1beta1_dataform_query_repository_directory_contents]
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.DirectoryEntry;
import com.google.cloud.dataform.v1beta1.QueryRepositoryDirectoryContentsRequest;
import com.google.cloud.dataform.v1beta1.RepositoryName;
import java.io.IOException;

public class QueryRepositoryDirectoryContents {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    queryRepositoryDirectoryContents(projectId, locationId, repositoryId);
  }

  /**
   * Queries directory contents of a Dataform repository without a remote Git connection.
   */
  public static void queryRepositoryDirectoryContents(
      String projectId, String locationId, String repositoryId) throws IOException {
    // Initialize client for sending requests.
    try (DataformClient client = DataformClient.create()) {
      String name = RepositoryName.of(projectId, locationId, repositoryId).toString();

      QueryRepositoryDirectoryContentsRequest request =
          QueryRepositoryDirectoryContentsRequest.newBuilder().setName(name).build();

      // Query directory contents in repositories without a remote Git connection.
      for (DirectoryEntry entry : client.queryRepositoryDirectoryContents(request).iterateAll()) {
        if (entry.hasFile()) {
          System.out.println("File: " + entry.getFile());
        } else if (entry.hasDirectory()) {
          System.out.println("Directory: " + entry.getDirectory());
        }
      }
    }
  }
}
// [END dataform_v1beta1_dataform_query_repository_directory_contents]