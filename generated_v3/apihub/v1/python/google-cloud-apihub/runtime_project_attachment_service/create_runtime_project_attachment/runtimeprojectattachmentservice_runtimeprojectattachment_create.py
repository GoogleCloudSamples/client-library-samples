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

# [START apihub_v1_runtimeprojectattachmentservice_runtimeprojectattachment_create]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.RuntimeProjectAttachmentServiceClient(transport="rest")


def create_runtime_project_attachment(
    project_id: str, location_id: str, runtime_project_attachment_id: str
) -> None:
    """Creates a runtime project attachment in API Hub.

    Args:
        project_id: The Google Cloud project ID of the API Hub host project (for
          example, 'example-project-id').
        location_id: The Google Cloud region where the API Hub instance is
          located (for example, 'us-central1').
        runtime_project_attachment_id: The ID of the runtime project attachment.
          Must match the project ID of the Google Cloud runtime project to
          attach (for example, 'example-runtime-project-id').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    runtime_project_attachment = apihub_v1.RuntimeProjectAttachment(
        runtime_project=f"projects/{runtime_project_attachment_id}"
    )

    try:
        response = client.create_runtime_project_attachment(
            parent=parent,
            runtime_project_attachment_id=runtime_project_attachment_id,
            runtime_project_attachment=runtime_project_attachment,
        )
        print(f"Created runtime project attachment: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Runtime project: {response.runtime_project}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create runtime project attachment "
            f"project_id={project_id} location_id={location_id} "
            f"runtime_project_attachment_id={runtime_project_attachment_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END apihub_v1_runtimeprojectattachmentservice_runtimeprojectattachment_create]