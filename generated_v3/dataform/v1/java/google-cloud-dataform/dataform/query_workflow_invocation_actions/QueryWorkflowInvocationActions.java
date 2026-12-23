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

// [START dataform_v1_dataform_query_workflow_invocation_actions]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.QueryWorkflowInvocationActionsRequest;
import com.google.cloud.dataform.v1.WorkflowInvocationAction;
import com.google.cloud.dataform.v1.WorkflowInvocationName;
import java.io.IOException;

public class QueryWorkflowInvocationActions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String workflowInvocationId = "example-workflow-invocation-id";
    queryWorkflowInvocationActions(projectId, locationId, repositoryId, workflowInvocationId);
  }

  public static void queryWorkflowInvocationActions(
      String projectId, String locationId, String repositoryId, String workflowInvocationId)
      throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String name =
          WorkflowInvocationName.of(projectId, locationId, repositoryId, workflowInvocationId)
              .toString();

      QueryWorkflowInvocationActionsRequest request =
          QueryWorkflowInvocationActionsRequest.newBuilder().setName(name).build();

      for (WorkflowInvocationAction action :
          client.queryWorkflowInvocationActions(request).iterateAll()) {
        System.out.println("Action target: " + action.getTarget().getName());
        System.out.println("Action state: " + action.getState());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: QueryWorkflowInvocationActions failed for invocation "
              + workflowInvocationId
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
// [END dataform_v1_dataform_query_workflow_invocation_actions]