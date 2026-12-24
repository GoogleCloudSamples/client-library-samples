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

# [START infra_manager_v1_config_export_preview_result]
import sys

import google.api_core.exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def export_preview_result(project_id: str, location_id: str, preview_id: str) -> None:
    """Exports the preview results from Infrastructure Manager.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        preview_id: The ID of the preview whose results are exported.
    """
    # Construct the parent preview resource name
    parent = f"projects/{project_id}/locations/{location_id}/previews/{preview_id}"

    request = config_v1.ExportPreviewResultRequest(parent=parent)

    try:
        response = client.export_preview_result(request=request)
        print(f"Exported preview result successfully for parent: {parent}")
        if response.result.binary_signed_uri:
            print(f"Binary signed URI: {response.result.binary_signed_uri}")
        if response.result.json_signed_uri:
            print(f"JSON signed URI: {response.result.json_signed_uri}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to export preview result for project_id={project_id} "
            f"location_id={location_id} preview_id={preview_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END infra_manager_v1_config_export_preview_result]