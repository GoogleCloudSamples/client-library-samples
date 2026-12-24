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

# [START apihub_v1_runtimeprojectattachmentservice_runtimeprojectattachments_list]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.RuntimeProjectAttachmentServiceClient(transport="rest")


def list_runtime_project_attachments(project_id: str, location_id: str) -> None:
    """List runtime project attachments in a specific location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = apihub_v1.ListRuntimeProjectAttachmentsRequest(
        parent=parent,
    )

    try:
        response = client.list_runtime_project_attachments(request=request)
        count = 0
        for attachment in response:
            count += 1
            print(f"Attachment name: {attachment.name}")
            print(f"Create time: {attachment.create_time}")
            print(f"Runtime project: {attachment.runtime_project}")
        print(f"Listed {count} runtime project attachment(s) in {parent}.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list runtime project attachments for project '{project_id}' in location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_runtimeprojectattachmentservice_runtimeprojectattachments_list]