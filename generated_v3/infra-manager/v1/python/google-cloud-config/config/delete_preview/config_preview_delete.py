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

# [START infra-manager_v1_config_preview_delete]
import sys

import google.api_core.exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def delete_preview(project_id: str, location_id: str, preview_id: str) -> None:
    """Deletes an Infrastructure Manager preview.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the preview is located (for example, 'us-central1').
        preview_id: The ID of the preview to delete (user-specified or server-generated).
    """
    name = f"projects/{project_id}/locations/{location_id}/previews/{preview_id}"

    try:
        # DeletePreview initiates a long-running operation
        operation = client.delete_preview(name=name)
        operation.result()
        print(f"Deleted preview: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: delete_preview failed for project_id={project_id}, "
            f"location_id={location_id}, preview_id={preview_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END infra-manager_v1_config_preview_delete]