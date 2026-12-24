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

// [START dataform_v1_dataform_compilationresults_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataform.v1.CompilationResult;
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.RepositoryName;
import java.io.IOException;

public class ListCompilationResults {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    listCompilationResults(projectId, locationId, repositoryId);
  }

  public static void listCompilationResults(
      String projectId, String locationId, String repositoryId) throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String parent = RepositoryName.of(projectId, locationId, repositoryId).toString();

      for (CompilationResult compilationResult : client.listCompilationResults(parent).iterateAll()) {
        System.out.println("Compilation result: " + compilationResult.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListCompilationResults request failed for repository "
              + repositoryId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create DataformClient: " + e.getMessage());
    }
  }
}
// [END dataform_v1_dataform_compilationresults_list]