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

// [START dataform_v1_dataform_read_repository_file]
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.ReadRepositoryFileRequest;
import com.google.cloud.dataform.v1.ReadRepositoryFileResponse;
import com.google.cloud.dataform.v1.RepositoryName;
import java.io.IOException;

public class ReadRepositoryFile {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String repositoryId = "example-repository-id";
    String path = "definitions/example.sql";
    readRepositoryFile(projectId, locationId, repositoryId, path);
  }

  /**
   * Reads the contents of a file from a Dataform repository.
   *
   * @param projectId Google Cloud project ID.
   * @param locationId Google Cloud region for the Dataform repository.
   * @param repositoryId Dataform repository ID.
   * @param path Relative path of the file in the repository.
   */
  public static void readRepositoryFile(
      String projectId, String locationId, String repositoryId, String path) throws IOException {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DataformClient client = DataformClient.create()) {
      String name = RepositoryName.of(projectId, locationId, repositoryId).toString();

      ReadRepositoryFileRequest request =
          ReadRepositoryFileRequest.newBuilder()
              .setName(name)
              .setPath(path)
              .build();

      ReadRepositoryFileResponse response = client.readRepositoryFile(request);
      System.out.println("Read file contents: " + response.getContents().toStringUtf8());
    }
  }
}
// [END dataform_v1_dataform_read_repository_file]