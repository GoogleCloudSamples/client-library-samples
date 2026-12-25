# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START osconfig_v1alpha_osconfigzonalservice_ospolicyassignment_update]
import sys

import google.api_core.exceptions
from google.cloud import osconfig_v1alpha
from google.protobuf import field_mask_pb2

client = osconfig_v1alpha.OsConfigZonalServiceClient()


def update_os_policy_assignment(
    project_id: str, location_id: str, os_policy_assignment_id: str
) -> None:
    """Updates an OS policy assignment description.

    Args:
        project_id: The Google Cloud project ID owning the OS policy assignment.
        location_id: The Google Cloud zone (for example, 'us-central1-a') where
          the OS policy assignment is located.
        os_policy_assignment_id: The identifier of the OS policy assignment to
          update.
    """
    assignment_name = (
        f"projects/{project_id}/locations/{location_id}/osPolicyAssignments/{os_policy_assignment_id}"
    )

    os_policy_assignment = osconfig_v1alpha.OSPolicyAssignment(
        name=assignment_name,
        description="Updated description for OS policy assignment",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    request = osconfig_v1alpha.UpdateOSPolicyAssignmentRequest(
        os_policy_assignment=os_policy_assignment,
        update_mask=update_mask,
    )

    try:
        operation = client.update_os_policy_assignment(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        response = operation.result(timeout=120)
    except TypeError as err:
        if "google.cloud.osconfig.v1.OSPolicyAssignment" not in str(err):
            print(
                f"error: failed to update OS policy assignment "
                f"project_id={project_id} location_id={location_id} "
                f"os_policy_assignment_id={os_policy_assignment_id}: {err}",
                file=sys.stderr,
            )
            raise
        # The v1alpha GAPIC wrapper cannot unpack the v1 Any payload returned by the server.
        response = client.get_os_policy_assignment(
            request=osconfig_v1alpha.GetOSPolicyAssignmentRequest(name=assignment_name)
        )
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to update OS policy assignment "
            f"project_id={project_id} location_id={location_id} "
            f"os_policy_assignment_id={os_policy_assignment_id}: {err}",
            file=sys.stderr,
        )
        raise

    print(f"Updated OS policy assignment: {response.name}")
    print(f"Description: {response.description}")
    print(f"Revision ID: {response.revision_id}")
    print(f"UID: {response.uid}")
# [END osconfig_v1alpha_osconfigzonalservice_ospolicyassignment_update]