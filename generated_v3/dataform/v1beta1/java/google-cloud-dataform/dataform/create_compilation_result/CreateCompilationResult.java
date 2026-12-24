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

// [START dataform_v1beta1_dataform_compilationresult_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataform.v1beta1.CompilationResult;
import com.google.cloud.dataform.v1beta1.DataformClient;
import java.io.IOException;

public class CreateCompilationResult {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    createCompilationResult(projectId, locationId, repositoryId);
  }

  public static void createCompilationResult(
      String projectId, String locationId, String repositoryId) throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/repositories/%s", projectId, locationId, repositoryId);
      CompilationResult compilationResult =
          CompilationResult.newBuilder().setGitCommitish("main").build();

      CompilationResult response = client.createCompilationResult(parent, compilationResult);
      System.out.println("Created compilation result: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: createCompilationResult failed for repository %s in project %s, location %s: %s",
              repositoryId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create DataformClient for repository %s in project %s, location %s: %s",
              repositoryId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END dataform_v1beta1_dataform_compilationresult_create]