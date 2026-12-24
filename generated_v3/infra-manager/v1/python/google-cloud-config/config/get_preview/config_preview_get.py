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

# [START infra_manager_v1_config_preview_get]
import sys

import google.api_core.exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def get_preview(project_id: str, location_id: str, preview_id: str) -> None:
    """Retrieves details of an Infrastructure Manager preview.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the preview is located (for example, 'us-central1').
        preview_id: The ID of the preview. Can be caller-specified or server-generated upon creation.
    """
    name = f"projects/{project_id}/locations/{location_id}/previews/{preview_id}"

    request = config_v1.GetPreviewRequest(
        name=name,
    )

    try:
        response = client.get_preview(request=request)
        print(f"Retrieved preview: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve preview {preview_id} in {project_id}/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END infra_manager_v1_config_preview_get]