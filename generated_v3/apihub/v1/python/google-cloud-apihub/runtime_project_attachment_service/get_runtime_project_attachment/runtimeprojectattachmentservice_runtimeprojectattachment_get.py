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

# [START apihub_v1_runtimeprojectattachmentservice_runtimeprojectattachment_get]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1


def get_runtime_project_attachment(
    project_id: str, location_id: str, runtime_project_attachment_id: str
) -> None:
    """Retrieves a runtime project attachment in API Hub.

    Args:
        project_id: The Google Cloud project ID of the API Hub host project.
        location_id: The Google Cloud region where the API Hub instance is located (for example, 'us-central1').
        runtime_project_attachment_id: The ID of the runtime project attachment to retrieve (which matches the project ID of the attached Google Cloud project).
    """
    client = apihub_v1.RuntimeProjectAttachmentServiceClient(transport="rest")
    name = f"projects/{project_id}/locations/{location_id}/runtimeProjectAttachments/{runtime_project_attachment_id}"

    request = apihub_v1.GetRuntimeProjectAttachmentRequest(
        name=name,
    )

    try:
        response = client.get_runtime_project_attachment(request=request)
        print(f"Create Time: {response.create_time}")
        print(f"Name: {response.name}")
        print(f"Runtime Project: {response.runtime_project}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to get runtime project attachment '{runtime_project_attachment_id}' "
            f"in project '{project_id}', location '{location_id}': {err}",
            file=sys.stderr,
        )
        raise


# [END apihub_v1_runtimeprojectattachmentservice_runtimeprojectattachment_get]