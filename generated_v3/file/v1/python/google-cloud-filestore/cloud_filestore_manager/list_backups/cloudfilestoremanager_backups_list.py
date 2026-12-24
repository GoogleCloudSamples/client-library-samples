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

# [START file_v1_cloudfilestoremanager_backups_list]
import sys

import google.api_core.exceptions
from google.cloud import filestore_v1

client = filestore_v1.CloudFilestoreManagerClient()


def list_backups(location_id: str, project_id: str) -> None:
    """List Filestore backups in a specified location or across all locations.

    Args:
        location_id: Specify a Google Cloud region (for example, 'us-central1') where Filestore backups reside, or '-' to list across all locations.
        project_id: Specify the Google Cloud project ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = filestore_v1.ListBackupsRequest(parent=parent)

    try:
        response = client.list_backups(request=request)
        for backup in response:
            print(f"Backup name: {backup.name}")
            print(f"State: {backup.state.name}")
            print(f"Capacity GiB: {backup.capacity_gb}")
            print(f"Source instance: {backup.source_instance}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list backups for project_id={project_id} location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END file_v1_cloudfilestoremanager_backups_list]