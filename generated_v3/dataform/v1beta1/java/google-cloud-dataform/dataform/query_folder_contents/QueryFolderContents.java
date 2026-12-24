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

// [START dataform_v1beta1_dataform_query_folder_contents]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.QueryFolderContentsRequest;

public class QueryFolderContents {

  public static void main(String[] args) throws Exception {
    // Specify the Google Cloud project ID, region, and folder ID.
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String folderId = "example-folder-id";

    queryFolderContents(projectId, locationId, folderId);
  }

  public static void queryFolderContents(String projectId, String locationId, String folderId)
      throws Exception {
    String folder =
        String.format("projects/%s/locations/%s/folders/%s", projectId, locationId, folderId);

    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DataformClient client = DataformClient.create()) {
      QueryFolderContentsRequest request =
          QueryFolderContentsRequest.newBuilder().setFolder(folder).build();

      DataformClient.QueryFolderContentsPagedResponse response =
          client.queryFolderContents(request);

      for (Object content : response.iterateAll()) {
        System.out.println("Folder content: " + content);
      }
      System.out.println("Successfully queried contents for folder: " + folder);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the folder exists and the folder ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: QueryFolderContents request failed for folder "
              + folderId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataform_v1beta1_dataform_query_folder_contents]