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

# [START osconfig_v1_osconfigzonalservice_ospolicyassignment_delete]
import sys

from google.api_core import gapic_v1
from google.api_core import operation as ga_operation
import google.api_core.exceptions
from google.cloud import osconfig_v1
import grpc


def delete_os_policy_assignment(
    project_id: str, location_id: str, os_policy_assignment_id: str
) -> None:
    """Deletes an OS policy assignment resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud zone or location where the OS policy
          assignment is located (for example, 'us-central1-a').
        os_policy_assignment_id: The ID of the OS policy assignment to delete.
    """
    client = osconfig_v1.OsConfigZonalServiceClient()

    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/osPolicyAssignments/{os_policy_assignment_id}"
    )

    request = osconfig_v1.DeleteOSPolicyAssignmentRequest(
        name=name,
    )
    metadata = (gapic_v1.routing_header.to_grpc_metadata((("name", request.name),)),)

    try:
        # The OS Config API returns OSPolicyAssignment in the LRO response,
        # whereas the generated client expects google.protobuf.Empty.
        raw_operation = client.transport.delete_os_policy_assignment(
            request,
            metadata=metadata,
        )
        operation = ga_operation.from_gapic(
            raw_operation,
            client.transport.operations_client,
            osconfig_v1.OSPolicyAssignment,
            metadata_type=osconfig_v1.OSPolicyAssignmentOperationMetadata,
        )
        print(f"Waiting for deletion operation to complete: {operation.operation.name}")
        operation.result()
        print(f"Successfully deleted OS policy assignment: {name}")
    except (google.api_core.exceptions.GoogleAPICallError, grpc.RpcError) as error:
        print(
            f"error: failed to delete OS policy assignment {os_policy_assignment_id} "
            f"in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END osconfig_v1_osconfigzonalservice_ospolicyassignment_delete]