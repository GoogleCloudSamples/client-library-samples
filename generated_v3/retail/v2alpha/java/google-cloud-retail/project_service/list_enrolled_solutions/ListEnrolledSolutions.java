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

// [START retail_v2alpha_projectservice_enrolledsolutions_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.ListEnrolledSolutionsResponse;
import com.google.cloud.retail.v2alpha.ProjectServiceClient;
import com.google.cloud.retail.v2alpha.SolutionType;

public class ListEnrolledSolutions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    listEnrolledSolutions(projectId);
  }

  public static void listEnrolledSolutions(String projectId) throws Exception {
    try (ProjectServiceClient client = ProjectServiceClient.create()) {
      // Format the parent project resource name
      String parent = String.format("projects/%s", projectId);

      ListEnrolledSolutionsResponse response = client.listEnrolledSolutions(parent);
      System.out.println("Enrolled solutions for " + parent + ":");
      for (SolutionType solution : response.getEnrolledSolutionsList()) {
        System.out.println("Solution: " + solution.name());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListEnrolledSolutions request failed for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_projectservice_enrolledsolutions_list]