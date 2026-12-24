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

package com.google.cloud.run.v2;

// [START run_v2_workerpools_iampolicy_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.run.v2.WorkerPoolsClient;
import com.google.iam.v1.Binding;
import com.google.iam.v1.GetIamPolicyRequest;
import com.google.iam.v1.Policy;
import java.io.IOException;

public class GetIamPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String workerPoolId = "example-worker-pool-id";
    getIamPolicy(projectId, locationId, workerPoolId);
  }

  public static void getIamPolicy(String projectId, String locationId, String workerPoolId)
      throws Exception {
    try (WorkerPoolsClient client = WorkerPoolsClient.create()) {
      String resource =
          String.format(
              "projects/%s/locations/%s/workerPools/%s", projectId, locationId, workerPoolId);
      GetIamPolicyRequest request =
          GetIamPolicyRequest.newBuilder().setResource(resource).build();

      Policy response = client.getIamPolicy(request);
      System.out.println("IAM policy retrieved successfully for: " + resource);
      for (Binding binding : response.getBindingsList()) {
        System.out.println(
            "Role: " + binding.getRole() + ", Members: " + binding.getMembersList());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetIamPolicy request failed for worker pool %s in location %s and project %s: %s",
              workerPoolId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create WorkerPoolsClient for worker pool %s in location %s and project %s: %s",
              workerPoolId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END run_v2_workerpools_iampolicy_get]