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

// [START dataform_v1_dataform_workflowinvocation_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.DeleteWorkflowInvocationRequest;
import com.google.cloud.dataform.v1.WorkflowInvocationName;

public class DeleteWorkflowInvocation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String repositoryId = "example-repository-id";
    String workflowInvocationId = "example-workflow-invocation-id";
    deleteWorkflowInvocation(projectId, locationId, repositoryId, workflowInvocationId);
  }

  public static void deleteWorkflowInvocation(
      String projectId, String locationId, String repositoryId, String workflowInvocationId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DataformClient client = DataformClient.create()) {
      String name =
          WorkflowInvocationName.of(projectId, locationId, repositoryId, workflowInvocationId)
              .toString();

      DeleteWorkflowInvocationRequest request =
          DeleteWorkflowInvocationRequest.newBuilder().setName(name).build();

      client.deleteWorkflowInvocation(request);
      System.out.println("Deleted workflow invocation: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteWorkflowInvocation request failed for invocation %s in repository %s, project %s, location %s: %s",
              workflowInvocationId, repositoryId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END dataform_v1_dataform_workflowinvocation_delete]