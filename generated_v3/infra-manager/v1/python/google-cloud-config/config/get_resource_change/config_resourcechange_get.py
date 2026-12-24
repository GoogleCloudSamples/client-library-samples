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

# [START infra-manager_v1_config_resourcechange_get]
import sys

import google.api_core.exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def get_resource_change(
    project_id: str,
    location_id: str,
    preview_id: str,
    resource_change_id: str,
) -> None:
    """Retrieve details of a specific resource change within a preview.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        preview_id: ID of the Preview (for example, 'example-preview-id').
        resource_change_id: Server-generated ID of the ResourceChange (for example, 'example-resourcechange-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/previews/{preview_id}/resourceChanges/{resource_change_id}"

    request = config_v1.GetResourceChangeRequest(
        name=name,
    )

    try:
        response = client.get_resource_change(request=request)
        print(f"Resource change name: {response.name}")
        print(f"Intent: {response.intent.name}")
        if response.terraform_info:
            print(f"Terraform address: {response.terraform_info.address}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get resource change '{resource_change_id}' in preview '{preview_id}' "
            f"(project_id={project_id}, location_id={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END infra-manager_v1_config_resourcechange_get]