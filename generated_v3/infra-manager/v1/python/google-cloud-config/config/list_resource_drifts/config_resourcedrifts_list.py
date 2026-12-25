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

# [START infra-manager_v1_config_resourcedrifts_list]
import sys

import google.api_core.exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def list_resource_drifts(project_id: str, location_id: str, preview_id: str) -> None:
    """Lists resource drifts for a preview resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the preview is located (for
          example, 'us-central1').
        preview_id: The ID of the preview to list resource drifts for.
    """
    parent = f"projects/{project_id}/locations/{location_id}/previews/{preview_id}"

    request = config_v1.ListResourceDriftsRequest(
        parent=parent,
    )

    try:
        response = client.list_resource_drifts(request=request)
        count = 0
        for resource_drift in response:
            count += 1
            print(f"Resource drift: {resource_drift.name}")
        if count == 0:
            print(f"No resource drifts found for preview: {preview_id}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list resource drifts for project={project_id}, "
            f"location={location_id}, preview={preview_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END infra-manager_v1_config_resourcedrifts_list]