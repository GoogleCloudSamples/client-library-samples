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

# [START alloydb_v1beta_alloydbadmin_backup_create]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def create_backup(
    backup_id: str, project_id: str, location_id: str, cluster_id: str
) -> None:
    """Creates a backup for an AlloyDB cluster.

    Args:
        backup_id: The caller-chosen ID for the backup to create. Must be 1-63
          characters, start with a lowercase letter, contain only lowercase
          letters, numbers, and hyphens, and end with a lowercase letter or number.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the cluster and backup reside.
        cluster_id: The ID of the source AlloyDB cluster to back up.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    backup = alloydb_v1beta.Backup(
        cluster_name=f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    )

    try:
        operation = client.create_backup(
            parent=parent,
            backup_id=backup_id,
            backup=backup,
        )
        response = operation.result()
        print(f"Backup Name: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create backup {backup_id} for cluster {cluster_id} "
            f"in project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_backup_create]