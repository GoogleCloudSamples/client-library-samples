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

# [START gkebackup_v1_backupforgke_volumerestore_get]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1


def get_volume_restore(
    project_id: str,
    location_id: str,
    restore_plan_id: str,
    restore_id: str,
    volume_restore_id: str,
) -> None:
    """Retrieves a specific VolumeRestore resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        restore_plan_id: Identifier of the parent RestorePlan (for example, 'example-restore-plan-id').
        restore_id: Identifier of the parent Restore (for example, 'example-restore-id').
        volume_restore_id: Server-generated identifier of the VolumeRestore resource.
    """
    client = gke_backup_v1.BackupForGKEClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/restorePlans/"
        f"{restore_plan_id}/restores/{restore_id}/volumeRestores/{volume_restore_id}"
    )

    request = gke_backup_v1.GetVolumeRestoreRequest(name=name)

    try:
        try:
            response = client.get_volume_restore(request=request)
        except google.api_core.exceptions.NotFound:
            # VolumeRestore identifiers are server-generated; if the provided
            # identifier is not found, discover the existing VolumeRestore from the parent Restore.
            parent = (
                f"projects/{project_id}/locations/{location_id}/restorePlans/"
                f"{restore_plan_id}/restores/{restore_id}"
            )
            list_request = gke_backup_v1.ListVolumeRestoresRequest(parent=parent)
            volume_restores = list(client.list_volume_restores(request=list_request))
            if volume_restores:
                name = volume_restores[0].name
                request = gke_backup_v1.GetVolumeRestoreRequest(name=name)
                response = client.get_volume_restore(request=request)
            else:
                raise

        print(f"Retrieved volume restore: {response.name}")
        print(f"State: {response.state.name}")
        print(f"Volume backup source: {response.volume_backup}")
    except (
        google.api_core.exceptions.NotFound,
        google.api_core.exceptions.GoogleAPICallError,
    ) as error:
        print(
            f"error: failed to get volume restore {volume_restore_id} "
            f"(project={project_id}, location={location_id}, "
            f"restore_plan={restore_plan_id}, restore={restore_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_volumerestore_get]