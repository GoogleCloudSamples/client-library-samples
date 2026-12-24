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

# [START memorystore_v1_memorystore_instance_delete]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1

client = memorystore_v1.MemorystoreClient()


def delete_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Deletes a Memorystore instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Memorystore instance is located (for example, 'us-central1').
        instance_id: The ID of the instance to delete (for example, 'example-instance-id'). Caller-chosen when created, 4 to 63 lowercase characters, numbers, and hyphens.
    """
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"

    request = memorystore_v1.DeleteInstanceRequest(
        name=name,
    )

    try:
        # DeleteInstance initiates a long-running operation
        operation = client.delete_instance(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        operation.result()
        print(f"Deleted instance: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete instance {instance_id} in projects/{project_id}/locations/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1_memorystore_instance_delete]