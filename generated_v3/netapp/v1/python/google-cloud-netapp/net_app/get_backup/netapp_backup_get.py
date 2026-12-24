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

# [START netapp_v1_netapp_backup_get]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def get_backup(
    project_id: str, location_id: str, backup_vault_id: str, backup_id: str
) -> None:
    """Retrieves details of an existing NetApp backup.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the NetApp backup vault and
          backup are located (for example, 'us-central1').
        backup_vault_id: The ID of the NetApp backup vault containing the backup
          (for example, 'example-backup-vault').
        backup_id: The ID of the NetApp backup to retrieve (for example,
          'example-backup').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/backupVaults/"
        f"{backup_vault_id}/backups/{backup_id}"
    )

    request = netapp_v1.GetBackupRequest(name=name)

    try:
        response = client.get_backup(request=request)
        print(f"Retrieved backup: {response.name}")
        print(f"State: {response.state.name}")
        print(f"Capacity GiB: {response.volume_usage_bytes // (1024 ** 3)}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve backup "
            f"(project_id={project_id}, location_id={location_id}, "
            f"backup_vault_id={backup_vault_id}, backup_id={backup_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_backup_get]