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

// [START run_v2_workerpools_set_iam_policy]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.run.v2.WorkerPoolsClient;
import com.google.iam.v1.Binding;
import com.google.iam.v1.Policy;
import com.google.iam.v1.SetIamPolicyRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class SetIamPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String workerPoolId = "example-worker-pool-id";
    setIamPolicy(projectId, locationId, workerPoolId);
  }

  public static void setIamPolicy(String projectId, String locationId, String workerPoolId)
      throws Exception {
    try (WorkerPoolsClient client = WorkerPoolsClient.create()) {
      String resource =
          String.format(
              "projects/%s/locations/%s/workerPools/%s", projectId, locationId, workerPoolId);

      Binding binding =
          Binding.newBuilder()
              .setRole("roles/run.viewer")
              .addMembers(
                  String.format(
                      "serviceAccount:%s-compute@developer.gserviceaccount.com", projectId))
              .build();

      Policy policy = Policy.newBuilder().addBindings(binding).build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("bindings").build();

      SetIamPolicyRequest request =
          SetIamPolicyRequest.newBuilder()
              .setResource(resource)
              .setPolicy(policy)
              .setUpdateMask(updateMask)
              .build();

      Policy response = client.setIamPolicy(request);
      System.out.println("Set IAM policy successfully for worker pool: " + resource);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the worker pool exists and the identifiers are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: SetIamPolicy request failed for worker pool "
              + workerPoolId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create WorkerPoolsClient: " + e.getMessage());
    }
  }
}
// [END run_v2_workerpools_set_iam_policy]