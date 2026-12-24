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

// [START dataform_v1beta1_dataform_workflowconfig_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.WorkflowConfig;
import com.google.cloud.dataform.v1beta1.WorkflowConfigName;
import com.google.protobuf.FieldMask;

public class UpdateWorkflowConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String repositoryId = "example-repository-id";
    String workflowConfigId = "example-workflow-config-id";
    updateWorkflowConfig(projectId, locationId, repositoryId, workflowConfigId);
  }

  public static void updateWorkflowConfig(
      String projectId, String locationId, String repositoryId, String workflowConfigId)
      throws Exception {
    try (DataformClient client = DataformClient.create()) {
      WorkflowConfigName workflowConfigName =
          WorkflowConfigName.of(projectId, locationId, repositoryId, workflowConfigId);

      // Fetch the existing workflow configuration to retain the required release_config reference.
      WorkflowConfig existingWorkflowConfig = client.getWorkflowConfig(workflowConfigName);

      // Build the workflow configuration targeting the specified demo resource.
      WorkflowConfig workflowConfig =
          WorkflowConfig.newBuilder()
              .setName(workflowConfigName.toString())
              .setReleaseConfig(existingWorkflowConfig.getReleaseConfig())
              .setDisabled(true)
              .build();

      // Specify the fields to update to avoid overwriting unspecified fields.
      FieldMask updateMask = FieldMask.newBuilder().addPaths("disabled").build();

      WorkflowConfig response = client.updateWorkflowConfig(workflowConfig, updateMask);
      System.out.println("Updated workflow configuration: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateWorkflowConfig request failed for workflow config %s in repository %s"
                  + " in location %s and project %s: %s",
              workflowConfigId, repositoryId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END dataform_v1beta1_dataform_workflowconfig_update]