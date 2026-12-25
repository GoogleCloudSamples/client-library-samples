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

# [START container_v1_clustermanager_operation_cancel]
import sys

import google.api_core.exceptions
from google.cloud import container_v1


def cancel_operation(project_id: str, location_id: str, operation_id: str) -> None:
    """Cancels an ongoing operation in Google Kubernetes Engine.

    Args:
        project_id: The Google Cloud project ID that owns the operation to cancel.
        location_id: The Google Cloud compute zone or region in which the operation is taking place.
        operation_id: The server-assigned identifier of the operation to cancel.
    """
    client = container_v1.ClusterManagerClient()

    if operation_id.startswith("projects/"):
        operation_name = operation_id
    else:
        operation_name = (
            f"projects/{project_id}/locations/{location_id}/operations/{operation_id}"
        )

    request = container_v1.CancelOperationRequest(
        name=operation_name,
    )

    try:
        client.cancel_operation(request=request)
        print(f"Cancellation requested for operation: {operation_name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: cancel_operation failed for project_id={project_id} "
            f"location_id={location_id} operation_id={operation_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END container_v1_clustermanager_operation_cancel]