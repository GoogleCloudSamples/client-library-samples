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

# [START alloydb_v1alpha_alloydbadmin_backup_get]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def get_backup(project_id: str, location_id: str, backup_id: str) -> None:
    """Retrieve an AlloyDB backup.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the backup resides (for example, 'us-central1').
        backup_id: The ID of the AlloyDB backup to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/backups/{backup_id}"

    try:
        response = client.get_backup(name=name)
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Cluster Name: {response.cluster_name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve backup {backup_id} in {project_id}/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_backup_get]