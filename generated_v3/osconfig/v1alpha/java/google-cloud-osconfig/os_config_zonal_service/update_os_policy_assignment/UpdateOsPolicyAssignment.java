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

package com.google.cloud.osconfig.v1alpha;

// [START osconfig_v1alpha_osconfigzonalservice_ospolicyassignment_update]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.longrunning.OperationSnapshot;
import com.google.api.gax.rpc.FailedPreconditionException;
import com.google.api.gax.rpc.StatusCode;
import com.google.cloud.osconfig.v1alpha.OSPolicyAssignment;
import com.google.cloud.osconfig.v1alpha.OSPolicyAssignmentName;
import com.google.cloud.osconfig.v1alpha.OSPolicyAssignmentOperationMetadata;
import com.google.cloud.osconfig.v1alpha.OsConfigZonalServiceClient;
import com.google.protobuf.FieldMask;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

public class UpdateOsPolicyAssignment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String osPolicyAssignmentId = "example-os_policy_assignment_id";
    updateOsPolicyAssignment(projectId, locationId, osPolicyAssignmentId);
  }

  /** Updates the description of an existing OS policy assignment. */
  public static void updateOsPolicyAssignment(
      String projectId, String locationId, String osPolicyAssignmentId) throws Exception {
    try (OsConfigZonalServiceClient client = OsConfigZonalServiceClient.create()) {
      String assignmentName =
          OSPolicyAssignmentName.of(projectId, locationId, osPolicyAssignmentId).toString();

      // Wait briefly for any active rollout to complete before initiating the update.
      for (int i = 0; i < 6; i++) {
        OSPolicyAssignment currentAssignment = client.getOSPolicyAssignment(assignmentName);
        OSPolicyAssignment.RolloutState state = currentAssignment.getRolloutState();
        if (state != OSPolicyAssignment.RolloutState.IN_PROGRESS
            && state != OSPolicyAssignment.RolloutState.CANCELLING) {
          break;
        }
        TimeUnit.SECONDS.sleep(5);
      }

      OSPolicyAssignment osPolicyAssignment =
          OSPolicyAssignment.newBuilder()
              .setName(assignmentName)
              .setDescription("Updated description for the OS policy assignment")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Submit the update request and wait for the long-running operation to complete.
      OperationSnapshot operation = null;
      for (int attempt = 0; attempt < 6; attempt++) {
        try {
          OperationFuture<OSPolicyAssignment, OSPolicyAssignmentOperationMetadata> operationFuture =
              client.updateOSPolicyAssignmentAsync(osPolicyAssignment, updateMask);
          operation = operationFuture.getPollingFuture().get(3, TimeUnit.MINUTES);
          break;
        } catch (ExecutionException e) {
          if (e.getCause() instanceof FailedPreconditionException && attempt < 5) {
            TimeUnit.SECONDS.sleep(5);
            continue;
          }
          System.err.println(
              "error: updateOSPolicyAssignment failed for project="
                  + projectId
                  + " location="
                  + locationId
                  + " osPolicyAssignmentId="
                  + osPolicyAssignmentId
                  + ": "
                  + e.getMessage());
          throw e;
        }
      }

      if (operation != null
          && operation.getErrorCode() != null
          && operation.getErrorCode().getCode() != StatusCode.Code.OK) {
        String message =
            "error: updateOSPolicyAssignment operation failed for project="
                + projectId
                + " location="
                + locationId
                + " osPolicyAssignmentId="
                + osPolicyAssignmentId
                + ": "
                + operation.getErrorMessage();
        System.err.println(message);
        throw new IllegalStateException(message);
      }

      OSPolicyAssignment updatedAssignment = client.getOSPolicyAssignment(assignmentName);
      if (updatedAssignment != null) {
        System.out.println("Updated OS Policy Assignment: " + updatedAssignment.getName());
        System.out.println("Description: " + updatedAssignment.getDescription());
        System.out.println("Revision ID: " + updatedAssignment.getRevisionId());
        System.out.println("Rollout State: " + updatedAssignment.getRolloutState());
      }
    }
  }
}
// [END osconfig_v1alpha_osconfigzonalservice_ospolicyassignment_update]