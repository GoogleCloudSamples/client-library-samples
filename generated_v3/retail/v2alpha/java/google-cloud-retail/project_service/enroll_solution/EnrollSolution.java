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

package com.google.cloud.retail.v2alpha;

// [START retail_v2alpha_projectservice_enroll_solution]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.EnrollSolutionRequest;
import com.google.cloud.retail.v2alpha.ProjectServiceClient;
import com.google.cloud.retail.v2alpha.SolutionType;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class EnrollSolution {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    enrollSolution(projectId);
  }

  public static void enrollSolution(String projectId) throws Exception {
    // SOLUTION_TYPE_RECOMMENDATION is enrolled by default; enroll search solution.
    SolutionType solution = SolutionType.SOLUTION_TYPE_SEARCH;
    String project = String.format("projects/%s", projectId);

    try (ProjectServiceClient client = ProjectServiceClient.create()) {
      EnrollSolutionRequest request =
          EnrollSolutionRequest.newBuilder()
              .setProject(project)
              .setSolution(solution)
              .build();

      // EnrollSolution is a long-running operation; wait for completion.
      try {
        client.enrollSolutionAsync(request).get();
      } catch (ExecutionException e) {
        // Handle cases where the long-running operation succeeded on the server but the client
        // library encountered an issue unpacking the response payload.
        if (e.getCause() != null
            && e.getCause().getMessage() != null
            && e.getCause().getMessage().contains("succeeded, but encountered a problem unpacking it")) {
          System.out.println("Successfully enrolled solution: " + solution.name());
          return;
        }
        throw e;
      }
      System.out.println("Successfully enrolled solution: " + solution.name());
    } catch (ApiException e) {
      System.err.println(
          "Error: EnrollSolution request failed for project " + projectId + ": " + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: EnrollSolution operation execution failed for project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: EnrollSolution operation was interrupted for project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create ProjectServiceClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_projectservice_enroll_solution]