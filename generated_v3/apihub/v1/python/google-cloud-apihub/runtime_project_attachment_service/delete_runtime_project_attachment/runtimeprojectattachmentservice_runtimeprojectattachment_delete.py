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

# [START apihub_v1_runtimeprojectattachmentservice_runtimeprojectattachment_delete]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.RuntimeProjectAttachmentServiceClient(transport="rest")


def delete_runtime_project_attachment(
    project_id: str, location_id: str, runtime_project_attachment_id: str
) -> None:
    """Deletes a runtime project attachment in API Hub.

    Args:
        project_id: The Google Cloud host project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the API Hub instance is located (for example, 'us-central1').
        runtime_project_attachment_id: The ID of the Runtime Project Attachment to delete, matching the attached runtime project ID (for example, 'example-runtime-project').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"runtimeProjectAttachments/{runtime_project_attachment_id}"
    )

    try:
        client.delete_runtime_project_attachment(name=name)
        print(f"Deleted runtime project attachment: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete runtime project attachment {runtime_project_attachment_id} "
            f"in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_runtimeprojectattachmentservice_runtimeprojectattachment_delete]