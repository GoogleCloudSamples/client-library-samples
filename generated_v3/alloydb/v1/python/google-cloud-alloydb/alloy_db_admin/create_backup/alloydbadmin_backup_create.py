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

# [START alloydb_v1_alloydbadmin_backup_create]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def create_backup(
    backup_id: str, project_id: str, location_id: str, cluster_id: str
) -> None:
    """Create a backup of an AlloyDB cluster.

    Args:
        backup_id: The ID of the backup to create. Must be 1 to 63 characters,
          start with a lowercase letter, end with a lowercase letter or number,
          and contain only lowercase letters, numbers, and hyphens.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster is located
          (for example, 'us-central1').
        cluster_id: The ID of the existing AlloyDB cluster to back up.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    cluster_name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    backup = alloydb_v1.Backup(
        cluster_name=cluster_name,
        type_=alloydb_v1.Backup.Type.ON_DEMAND,
    )

    try:
        # CreateBackup is a long-running operation; wait for it to complete.
        operation = client.create_backup(
            parent=parent,
            backup_id=backup_id,
            backup=backup,
        )
        response = operation.result()
        print(f"Created backup: {response.name}")
        print(f"Backup state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: failed to create backup {backup_id!r} for cluster {cluster_id!r} in {parent}: {exc}",
            file=sys.stderr,
        )
        raise


# [END alloydb_v1_alloydbadmin_backup_create]