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

// [START dataform_v1beta1_dataform_workflowconfig_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.WorkflowConfigName;

public class DeleteWorkflowConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String workflowConfigId = "example-workflow_config_id";
    deleteWorkflowConfig(projectId, locationId, repositoryId, workflowConfigId);
  }

  public static void deleteWorkflowConfig(
      String projectId, String locationId, String repositoryId, String workflowConfigId)
      throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String name =
          WorkflowConfigName.of(projectId, locationId, repositoryId, workflowConfigId).toString();
      client.deleteWorkflowConfig(name);
      System.out.println("Deleted workflow configuration: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteWorkflowConfig request failed for workflow config "
              + workflowConfigId
              + " in repository "
              + repositoryId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataform_v1beta1_dataform_workflowconfig_delete]