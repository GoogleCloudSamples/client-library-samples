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

# [START infra_manager_v1_config_resourcechanges_list]
import sys

from google.api_core import exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def list_resource_changes(project_id: str, location_id: str, preview_id: str) -> None:
    """List resource changes for an Infrastructure Manager preview.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the preview was created (for
          example, 'us-central1').
        preview_id: The preview ID (for example, 'example-preview-id').
    """
    parent = f"projects/{project_id}/locations/{location_id}/previews/{preview_id}"

    request = config_v1.ListResourceChangesRequest(
        parent=parent,
    )

    try:
        response = client.list_resource_changes(request=request)
        for resource_change in response:
            print(f"Resource change: {resource_change.name}")
            if resource_change.terraform_info:
                print(f"  Address: {resource_change.terraform_info.address}")
            print(f"  Intent: {resource_change.intent.name}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list resource changes for project={project_id}, "
            f"location={location_id}, preview={preview_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END infra_manager_v1_config_resourcechanges_list]