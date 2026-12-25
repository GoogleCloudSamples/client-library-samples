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

// [START dataform_v1_dataform_compilationresult_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataform.v1.CompilationResult;
import com.google.cloud.dataform.v1.CompilationResultName;
import com.google.cloud.dataform.v1.DataformClient;

public class GetCompilationResult {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String compilationResultId = "example-compilation_result_id";
    getCompilationResult(projectId, locationId, repositoryId, compilationResultId);
  }

  public static void getCompilationResult(
      String projectId, String locationId, String repositoryId, String compilationResultId)
      throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String name =
          CompilationResultName.of(projectId, locationId, repositoryId, compilationResultId)
              .toString();

      CompilationResult compilationResult = client.getCompilationResult(name);
      System.out.println("Successfully retrieved compilation result: " + compilationResult.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetCompilationResult request failed for compilation result %s in repository %s, location %s, project %s: %s",
              compilationResultId, repositoryId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END dataform_v1_dataform_compilationresult_get]