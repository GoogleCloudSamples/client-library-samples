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

// [START dataform_v1_dataform_query_repository_directory_contents]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.DirectoryEntry;
import com.google.cloud.dataform.v1.QueryRepositoryDirectoryContentsRequest;
import com.google.cloud.dataform.v1.RepositoryName;
import java.io.IOException;

public class QueryRepositoryDirectoryContents {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    queryRepositoryDirectoryContents(projectId, locationId, repositoryId);
  }

  public static void queryRepositoryDirectoryContents(
      String projectId, String locationId, String repositoryId) throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String name = RepositoryName.of(projectId, locationId, repositoryId).toString();

      QueryRepositoryDirectoryContentsRequest request =
          QueryRepositoryDirectoryContentsRequest.newBuilder().setName(name).build();

      for (DirectoryEntry entry : client.queryRepositoryDirectoryContents(request).iterateAll()) {
        if (entry.hasDirectory()) {
          System.out.println("Directory: " + entry.getDirectory());
        } else if (entry.hasFile()) {
          System.out.println("File: " + entry.getFile());
        }
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: QueryRepositoryDirectoryContents request failed for repository "
              + repositoryId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataform_v1_dataform_query_repository_directory_contents]