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

// [START dataform_v1_dataform_workflowconfig_create]
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.InvocationConfig;
import com.google.cloud.dataform.v1.Repository;
import com.google.cloud.dataform.v1.WorkflowConfig;

public class CreateWorkflowConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String workflowConfigId = "example-workflow-config-id";
    String releaseConfigId = "example-release-config-id";
    createWorkflowConfig(projectId, locationId, repositoryId, workflowConfigId, releaseConfigId);
  }

  public static void createWorkflowConfig(
      String projectId,
      String locationId,
      String repositoryId,
      String workflowConfigId,
      String releaseConfigId)
      throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/repositories/%s", projectId, locationId, repositoryId);
      String releaseConfig =
          String.format(
              "projects/%s/locations/%s/repositories/%s/releaseConfigs/%s",
              projectId, locationId, repositoryId, releaseConfigId);

      Repository repository = client.getRepository(parent);
      WorkflowConfig.Builder workflowConfigBuilder =
          WorkflowConfig.newBuilder()
              .setReleaseConfig(releaseConfig)
              .setCronSchedule("0 0 * * *")
              .setTimeZone("UTC");

      if (!repository.getServiceAccount().isEmpty()) {
        workflowConfigBuilder.setInvocationConfig(
            InvocationConfig.newBuilder()
                .setServiceAccount(repository.getServiceAccount())
                .build());
      }

      WorkflowConfig workflowConfig = workflowConfigBuilder.build();

      WorkflowConfig response =
          client.createWorkflowConfig(parent, workflowConfig, workflowConfigId);
      System.out.println("Workflow config created: " + response.getName());
    }
  }
}
// [END dataform_v1_dataform_workflowconfig_create]