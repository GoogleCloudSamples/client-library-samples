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

# [START dlp_v2_dlpservice_connection_update]
import sys

import google.api_core.exceptions
from google.cloud import dlp_v2
from google.protobuf import field_mask_pb2

client = dlp_v2.DlpServiceClient()


def update_connection(project_id: str, location_id: str, connection_id: str) -> None:
    """Updates an existing Cloud Data Loss Prevention connection.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        connection_id: Server-generated identifier of the Connection (for example, 'example-connection-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/connections/{connection_id}"
    connection = dlp_v2.Connection(state=dlp_v2.ConnectionState.AVAILABLE)
    update_mask = field_mask_pb2.FieldMask(paths=["state"])

    request = dlp_v2.UpdateConnectionRequest(
        name=name,
        connection=connection,
        update_mask=update_mask,
    )

    try:
        response = client.update_connection(request=request)
        print(f"Updated connection: {response.name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update connection {connection_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dlp_v2_dlpservice_connection_update]