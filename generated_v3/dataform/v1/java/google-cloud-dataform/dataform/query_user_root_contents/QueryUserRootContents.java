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

// [START dataform_v1_dataform_query_user_root_contents]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.QueryUserRootContentsResponse.RootContentsEntry;
import java.io.IOException;

public class QueryUserRootContents {

  public static void main(String[] args) throws Exception {
    // TODO(developer): Replace these variables before running the sample.
    String projectId = "example-project-id";
    String locationId = "us-central1";
    queryUserRootContents(projectId, locationId);
  }

  public static void queryUserRootContents(String projectId, String locationId) throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String location = String.format("projects/%s/locations/%s", projectId, locationId);

      for (RootContentsEntry entry : client.queryUserRootContents(location).iterateAll()) {
        if (entry.hasRepository()) {
          System.out.println("Repository: " + entry.getRepository());
        }
      }
      System.out.println("Queried user root contents successfully.");
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the location exists and the project ID and location ID are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: QueryUserRootContents request failed for location %s in project %s: %s",
              locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create DataformClient for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END dataform_v1_dataform_query_user_root_contents]