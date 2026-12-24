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

# [START netapp_v1_netapp_backup_update]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1
from google.protobuf import field_mask_pb2

client = netapp_v1.NetAppClient()


def update_backup(
    project_id: str, location_id: str, backup_vault_id: str, backup_id: str
) -> None:
    """Update the description of a NetApp backup.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the backup vault resides.
        backup_vault_id: The identifier of the existing NetApp backup vault.
        backup_id: The identifier of the existing NetApp backup to update.
    """
    backup_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backupVaults/{backup_vault_id}/backups/{backup_id}"
    )

    update_mask = field_mask_pb2.FieldMask(paths=["description"])
    backup = netapp_v1.Backup(
        name=backup_name,
        description="Updated backup description.",
    )

    request = netapp_v1.UpdateBackupRequest(
        update_mask=update_mask,
        backup=backup,
    )

    try:
        operation = client.update_backup(request=request)
        response = operation.result()
        print(f"Updated backup: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update backup (project_id={project_id}, "
            f"location_id={location_id}, backup_vault_id={backup_vault_id}, "
            f"backup_id={backup_id}): {error}",
            file=sys.stderr,
        )
        raise


# [END netapp_v1_netapp_backup_update]