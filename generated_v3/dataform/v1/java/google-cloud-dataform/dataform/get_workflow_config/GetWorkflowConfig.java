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

// [START dataform_v1_dataform_workflowconfig_get]
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.WorkflowConfig;
import com.google.cloud.dataform.v1.WorkflowConfigName;

public class GetWorkflowConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String workflowConfigId = "example-workflow-config-id";
    getWorkflowConfig(projectId, locationId, repositoryId, workflowConfigId);
  }

  public static void getWorkflowConfig(
      String projectId, String locationId, String repositoryId, String workflowConfigId)
      throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String name =
          WorkflowConfigName.of(projectId, locationId, repositoryId, workflowConfigId).toString();

      WorkflowConfig response = client.getWorkflowConfig(name);
      System.out.println("Retrieved workflow config: " + response.getName());
    }
  }
}
// [END dataform_v1_dataform_workflowconfig_get]