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

# [START memorystore_v1beta_memorystore_backup_instance]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1beta

client = memorystore_v1beta.MemorystoreClient(transport="rest")


def backup_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Use the backup_instance method

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        instance_id: The ID of the existing Memorystore instance to back up (caller-chosen during creation).
    """
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"

    request = memorystore_v1beta.BackupInstanceRequest(
        name=name,
    )

    try:
        operation = client.backup_instance(request=request)
        print(f"Waiting for operation {operation.operation.name} to complete...")
        response = operation.result()
        print(f"Backup completed for instance: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to back up Memorystore instance {instance_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1beta_memorystore_backup_instance]