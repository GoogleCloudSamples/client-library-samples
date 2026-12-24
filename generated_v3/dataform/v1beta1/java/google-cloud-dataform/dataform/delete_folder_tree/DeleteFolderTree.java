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

// [START dataform_v1beta1_dataform_foldertree_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.DeleteFolderTreeRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteFolderTree {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String folderId = "example-folder-id";
    deleteFolderTree(projectId, locationId, folderId);
  }

  public static void deleteFolderTree(String projectId, String locationId, String folderId)
      throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/folders/%s", projectId, locationId, folderId);

      DeleteFolderTreeRequest request =
          DeleteFolderTreeRequest.newBuilder().setName(name).build();

      // DeleteFolderTree is a long-running operation; wait for completion.
      client.deleteFolderTreeAsync(request).get(300, TimeUnit.SECONDS);
      System.out.println("Deleted folder tree: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteFolderTree request failed for folder %s in project %s and location %s: %s",
              folderId, projectId, locationId, e.getMessage()));
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            String.format(
                "Error: DeleteFolderTree request failed for folder %s in project %s and location %s: %s",
                folderId, projectId, locationId, e.getCause().getMessage()));
      } else {
        System.err.println(
            String.format(
                "Error: DeleteFolderTree request failed for folder %s in project %s and location %s: %s",
                folderId, projectId, locationId, e.getMessage()));
      }
    } catch (InterruptedException | TimeoutException e) {
      System.err.println(
          String.format(
              "Error: DeleteFolderTree operation timed out or was interrupted for folder %s in project %s and location %s: %s",
              folderId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create DataformClient for project %s and location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END dataform_v1beta1_dataform_foldertree_delete]