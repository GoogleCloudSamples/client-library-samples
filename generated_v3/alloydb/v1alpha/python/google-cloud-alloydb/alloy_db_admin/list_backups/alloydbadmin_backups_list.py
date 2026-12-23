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

# [START alloydb_v1alpha_alloydbadmin_backups_list]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def list_backups(project_id: str, location_id: str) -> None:
    """List AlloyDB backups in a specific location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB backups reside (for example, "us-central1").
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        request = alloydb_v1alpha.ListBackupsRequest(parent=parent)
        page_result = client.list_backups(request=request)

        for backup in page_result:
            print(f"Backup: {backup.name}")
            print(f"Create Time: {backup.create_time}")
            print(f"Display Name: {backup.display_name}")
            print(f"State: {backup.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list backups for project_id={project_id}, location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_backups_list]