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

# [START container_cluster_manager_cancel_operation]
import sys

import google.api_core.exceptions
from google.cloud import container_v1beta1


def cancel_operation(project_id: str, location_id: str, operation_id: str) -> None:
    """Cancels an active operation in Google Kubernetes Engine.

    Args:
        project_id: The Google Cloud project ID hosting the operation.
        location_id: The Google Cloud region or zone where the operation is running.
        operation_id: The server-assigned ID of the operation to cancel.
    """
    client = container_v1beta1.ClusterManagerClient()

    name = f"projects/{project_id}/locations/{location_id}/operations/{operation_id}"

    request = container_v1beta1.CancelOperationRequest(
        name=name,
    )

    try:
        client.cancel_operation(request=request)
        print(f"Operation ID: {operation_id}")
        print(f"Resource Name: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to cancel operation {operation_id} in project {project_id} location {location_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END container_cluster_manager_cancel_operation]