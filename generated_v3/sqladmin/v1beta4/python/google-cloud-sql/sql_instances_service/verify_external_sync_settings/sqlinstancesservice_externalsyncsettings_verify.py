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

# [START sql_instances_verify_external_sync_settings]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def verify_external_sync_settings(project: str, instance_id: str) -> None:
    """Verifies external sync settings for a Cloud SQL replica instance.

    Args:
        project: The Google Cloud project ID.
        instance_id: The Cloud SQL instance ID.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    request = sqladmin_v1beta4.SqlInstancesVerifyExternalSyncSettingsRequest(
        project=project,
        instance=instance_id,
        verify_connection_only=True,
    )

    try:
        response = client.verify_external_sync_settings(request=request)
        print(f"Errors: {len(response.errors)}")
        print(f"Kind: {response.kind}")
        print(f"Warnings: {len(response.warnings)}")
        for error in response.errors:
            print(f"Error detail: {error.detail}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to verify external sync settings for project={project}, instance_id={instance_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END sql_instances_verify_external_sync_settings]