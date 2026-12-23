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

// [START dataform_v1_dataform_query_folder_contents]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataform.v1.DataformClient;
import java.io.IOException;

public class QueryFolderContents {

  public static void main(String[] args) throws Exception {
    // TODO(developer): Replace these variables before running the sample.
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String folderId = "example-folder-id";
    queryFolderContents(projectId, locationId, folderId);
  }

  public static void queryFolderContents(String projectId, String locationId, String folderId)
      throws Exception {
    // Initialize the client that will be used to send requests. The client can be reused
    // across multiple requests and uses Application Default Credentials by default.
    try (DataformClient client = DataformClient.create()) {
      String folder =
          String.format("projects/%s/locations/%s/folders/%s", projectId, locationId, folderId);

      System.out.println("Querying contents for folder: " + folder);
      for (Object content : client.queryFolderContents(folder).iterateAll()) {
        System.out.println("Folder content: " + content);
      }
      System.out.println("Query folder contents completed successfully.");
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the folder exists and the identifier is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: QueryFolderContents request failed for folder %s in project %s and location %s: %s",
              folderId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println("Error: Failed to initialize DataformClient: " + e.getMessage());
    }
  }
}
// [END dataform_v1_dataform_query_folder_contents]