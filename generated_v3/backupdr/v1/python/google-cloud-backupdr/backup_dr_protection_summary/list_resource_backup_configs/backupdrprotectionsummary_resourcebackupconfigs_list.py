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

# [START backupdr_v1_backupdrprotectionsummary_resourcebackupconfigs_list]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1

client = backupdr_v1.BackupDrProtectionSummaryClient()


def list_resource_backup_configs(project_id: str, location_id: str) -> None:
    """List resource backup configurations for a given project and location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region (for example, 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = backupdr_v1.ListResourceBackupConfigsRequest(
        parent=parent,
    )

    try:
        response = client.list_resource_backup_configs(request=request)
        for resource_backup_config in response:
            print(f"Resource backup config name: {resource_backup_config.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list resource backup configurations for project={project_id} location={location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END backupdr_v1_backupdrprotectionsummary_resourcebackupconfigs_list]