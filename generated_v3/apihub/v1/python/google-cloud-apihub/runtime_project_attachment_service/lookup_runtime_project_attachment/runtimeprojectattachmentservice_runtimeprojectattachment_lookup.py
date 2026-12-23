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

# [START apihub_v1_runtimeprojectattachmentservice_lookup_runtime_project_attachment]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1


def lookup_runtime_project_attachment(project_id: str, location_id: str) -> None:
    """Looks up a runtime project attachment in API hub.

    Args:
        project_id: The Google Cloud project ID of the runtime project to look up.
        location_id: The Google Cloud location ID (for example, 'us-central1').
    """
    client = apihub_v1.RuntimeProjectAttachmentServiceClient(transport="rest")
    name = f"projects/{project_id}/locations/{location_id}"

    request = apihub_v1.LookupRuntimeProjectAttachmentRequest(
        name=name,
    )

    try:
        response = client.lookup_runtime_project_attachment(request=request)
        attachment = response.runtime_project_attachment
        if attachment and attachment.name:
            print(f"Resource ID: {attachment.name}")
            print(f"Creation Date: {attachment.create_time}")
            print(f"Runtime Project: {attachment.runtime_project}")
        else:
            print(
                f"No runtime project attachment found for project {project_id} in {location_id}."
            )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to look up runtime project attachment for project={project_id} location={location_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END apihub_v1_runtimeprojectattachmentservice_lookup_runtime_project_attachment]