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

// [START dataform_v1_dataform_write_file]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.WorkspaceName;
import com.google.cloud.dataform.v1.WriteFileRequest;
import com.google.protobuf.ByteString;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class WriteFile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String workspaceId = "example-workspace_id";
    writeFile(projectId, locationId, repositoryId, workspaceId);
  }

  public static void writeFile(
      String projectId, String locationId, String repositoryId, String workspaceId)
      throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String workspace =
          WorkspaceName.of(projectId, locationId, repositoryId, workspaceId).toString();
      String path = "definitions/quickstart.sqlx";
      byte[] contents =
          "config { type: \"view\" } SELECT 1 as id;".getBytes(StandardCharsets.UTF_8);

      WriteFileRequest request =
          WriteFileRequest.newBuilder()
              .setWorkspace(workspace)
              .setPath(path)
              .setContents(ByteString.copyFrom(contents))
              .build();

      client.writeFile(request);
      System.out.println("Successfully wrote file: " + path);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the workspace exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: WriteFile request failed for workspace %s in repository %s, location %s,"
                  + " project %s: %s",
              workspaceId, repositoryId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END dataform_v1_dataform_write_file]