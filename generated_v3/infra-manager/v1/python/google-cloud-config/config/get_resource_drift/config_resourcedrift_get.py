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

# [START infra_manager_v1_config_resourcedrift_get]
import sys

import google.api_core.exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def get_resource_drift(
    project_id: str, location_id: str, preview_id: str, resource_drift_id: str
) -> None:
    """Retrieves details of a resource drift from an Infrastructure Manager preview.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region (for example, 'us-central1').
        preview_id: The preview identifier (for example, 'example-preview-id').
        resource_drift_id: Server-generated ID of the ResourceDrift.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"previews/{preview_id}/resourceDrifts/{resource_drift_id}"
    )

    request = config_v1.GetResourceDriftRequest(
        name=name,
    )

    try:
        response = client.get_resource_drift(request=request)
        print(f"Resource Drift ID: {response.name}")
        print(f"Property Drifts Count: {len(response.property_drifts)}")
        if response.terraform_info:
            print(f"Terraform Address: {response.terraform_info.address}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get resource drift {resource_drift_id} in "
            f"project {project_id}, location {location_id}, preview {preview_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END infra_manager_v1_config_resourcedrift_get]