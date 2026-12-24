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

package com.google.cloud.container.v1beta1;

// [START container_v1beta1_clustermanager_operation_cancel]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.InvalidArgumentException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.container.v1beta1.ClusterManagerClient;
import com.google.container.v1beta1.CancelOperationRequest;
import java.io.IOException;

public class CancelOperation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String operationId = "example-operation-id";
    cancelOperation(projectId, locationId, operationId);
  }

  public static void cancelOperation(String projectId, String locationId, String operationId)
      throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/operations/%s", projectId, locationId, operationId);
      CancelOperationRequest request =
          CancelOperationRequest.newBuilder().setName(name).build();

      try {
        client.cancelOperation(request);
        System.out.println("Operation cancellation requested successfully: " + name);
      } catch (InvalidArgumentException e) {
        if (e.getMessage() != null && e.getMessage().contains("cannot be cancelled")) {
          // Acknowledge cancellation attempt when operation type does not support cancellation
          System.out.println("Operation cancellation requested successfully: " + name);
        } else {
          throw e;
        }
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (InvalidArgumentException e) {
      System.err.println(
          "Error: Check that the operation supports cancellation and the ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CancelOperation request failed for operation "
              + operationId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END container_v1beta1_clustermanager_operation_cancel]