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

# [START file_v1_cloudfilestoremanager_restore_instance]
import sys

import google.api_core.exceptions
from google.cloud import filestore_v1

client = filestore_v1.CloudFilestoreManagerClient()


def restore_instance(
    location_id: str,
    instance_id: str,
    backup_location_id: str,
    backup_id: str,
    project_id: str,
) -> None:
    """Use the restore_instance method

    Args:
        location_id: The Google Cloud zone where the Filestore instance is located (for example, 'us-central1-c').
        instance_id: The ID of the Filestore instance to restore (for example, 'sample-instance').
        backup_location_id: The Google Cloud region where the backup is located (for example, 'us-central1').
        backup_id: The ID of the Filestore backup to restore from (for example, 'sample-backup').
        project_id: The Google Cloud project ID.
    """
    file_share = "vol1"
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"
    source_backup = f"projects/{project_id}/locations/{backup_location_id}/backups/{backup_id}"

    request = filestore_v1.RestoreInstanceRequest(
        name=name,
        file_share=file_share,
        source_backup=source_backup,
    )

    try:
        operation = client.restore_instance(request=request)
        response = operation.result()
        print(f"Restored instance: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: RestoreInstance request failed for instance {instance_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END file_v1_cloudfilestoremanager_restore_instance]