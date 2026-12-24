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

package com.google.cloud.resourcemanager.v3;

// [START cloudresourcemanager_v3_projects_projects_search]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.resourcemanager.v3.ProjectsClient;
import java.io.IOException;

public class SearchProjects {

  public static void main(String[] args) throws Exception {
    searchProjects();
  }

  public static void searchProjects() throws Exception {
    // Query condition to search for active projects that the caller has permission to view.
    String query = "state:ACTIVE";

    try (ProjectsClient client = ProjectsClient.create()) {
      for (Project project : client.searchProjects(query).iterateAll()) {
        System.out.println("Project ID: " + project.getProjectId());
        System.out.println("Resource Name: " + project.getName());
        System.out.println("Display Name: " + project.getDisplayName());
        System.out.println("State: " + project.getState());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: SearchProjects request failed for query '" + query + "': " + e.getMessage());
    }
  }
}
// [END cloudresourcemanager_v3_projects_projects_search]