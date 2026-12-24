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

# [START migrationcenter_v1_migrationcenter_errorframe_get]
import sys

import google.api_core.exceptions
from google.cloud import migrationcenter_v1

client = migrationcenter_v1.MigrationCenterClient()


def get_error_frame(
    project_id: str, location_id: str, source_id: str, error_frame_id: str
) -> None:
    """Retrieve a Migration Center error frame for a source.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Migration Center source is located (for example, 'us-central1').
        source_id: The caller-chosen ID of the Source (for example, 'example-source-id').
        error_frame_id: The server-generated ID of the ErrorFrame (for example, 'example-errorframe-id'). Read this from a ListErrorFrames response.
    """
    name = f"projects/{project_id}/locations/{location_id}/sources/{source_id}/errorFrames/{error_frame_id}"

    request = migrationcenter_v1.GetErrorFrameRequest(
        name=name,
    )

    try:
        response = client.get_error_frame(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Ingestion time: {response.ingestion_time}")
        print(f"Violations count: {len(response.violations)}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: Failed to retrieve error frame '{error_frame_id}' in project '{project_id}', location '{location_id}', source '{source_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END migrationcenter_v1_migrationcenter_errorframe_get]