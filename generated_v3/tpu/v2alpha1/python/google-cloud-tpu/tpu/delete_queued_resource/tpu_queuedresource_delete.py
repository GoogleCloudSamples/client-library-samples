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

# [START tpu_delete_queued_resource]
import sys

import google.api_core.exceptions
import google.api_core.operation
from google.cloud import tpu_v2alpha1
from google.protobuf import empty_pb2


def delete_queued_resource(
    project_id: str, location_id: str, queued_resource_id: str
) -> None:
    """Delete a Cloud TPU queued resource.

    Args:
        project_id: The Google Cloud project ID hosting the queued resource.
        location_id: The Google Cloud TPU location (for example, 'us-central1-a').
        queued_resource_id: The identifier of the queued resource to delete.
    """
    client = tpu_v2alpha1.TpuClient()

    name = f"projects/{project_id}/locations/{location_id}/queuedResources/{queued_resource_id}"

    request = tpu_v2alpha1.DeleteQueuedResourceRequest(
        name=name,
        force=True,
    )

    try:
        operation = client.delete_queued_resource(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        empty_operation = google.api_core.operation.from_gapic(
            operation.operation,
            client.transport.operations_client,
            empty_pb2.Empty,
        )
        empty_operation.result()
        print(f"Deleted queued resource: {name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"error: queued resource not found (project_id={project_id}, location_id={location_id}, queued_resource_id={queued_resource_id}): {exc}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete queued resource (project_id={project_id}, location_id={location_id}, queued_resource_id={queued_resource_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END tpu_delete_queued_resource]