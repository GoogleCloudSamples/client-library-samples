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

# [START memorystore_v1_memorystore_backup_instance]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1

client = memorystore_v1.MemorystoreClient()


def backup_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Creates a backup of a Memorystore instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the instance is located (for example, 'us-central1').
        instance_id: The ID of the Memorystore instance to back up. This is a caller-chosen identifier established when the instance was created.
    """
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"

    request = memorystore_v1.BackupInstanceRequest(
        name=name,
    )

    try:
        operation = client.backup_instance(request=request)
        response = operation.result()
        print(f"Backup created successfully for instance: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the instance ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as e:
        print(
            f"Error: Check that the instance is in ACTIVE state with no ongoing operations: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: BackupInstance request failed for instance {instance_id} in location {location_id} of project {project_id}: {e}",
            file=sys.stderr,
        )
# [END memorystore_v1_memorystore_backup_instance]