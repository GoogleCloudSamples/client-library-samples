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

// [START dataform_v1_dataform_workflowconfigs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.RepositoryName;
import com.google.cloud.dataform.v1.WorkflowConfig;

public class ListWorkflowConfigs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    listWorkflowConfigs(projectId, locationId, repositoryId);
  }

  public static void listWorkflowConfigs(String projectId, String locationId, String repositoryId)
      throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String parent = RepositoryName.of(projectId, locationId, repositoryId).toString();

      for (WorkflowConfig workflowConfig : client.listWorkflowConfigs(parent).iterateAll()) {
        System.out.println("Workflow config: " + workflowConfig.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListWorkflowConfigs request failed for repository "
              + repositoryId
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataform_v1_dataform_workflowconfigs_list]