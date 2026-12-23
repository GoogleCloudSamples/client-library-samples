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

# [START storage_v2_storagecontrol_projectintelligenceconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import storage_control_v2
from google.protobuf import field_mask_pb2

client = storage_control_v2.StorageControlClient()


def update_project_intelligence_config(project_id: str, location_id: str) -> None:
    """Updates the Storage Intelligence configuration for a Google Cloud project.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID. Cloud Storage enforces the
          'global' location for IntelligenceConfig resources.
    """
    intelligence_config = storage_control_v2.IntelligenceConfig(
        name=f"projects/{project_id}/locations/{location_id}/intelligenceConfig",
        edition_config=storage_control_v2.IntelligenceConfig.EditionConfig.DISABLED,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["edition_config"])

    try:
        response = client.update_project_intelligence_config(
            intelligence_config=intelligence_config,
            update_mask=update_mask,
        )
        print(f"Updated Storage Intelligence configuration: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateProjectIntelligenceConfig request failed for configuration {intelligence_config.name} in location {location_id} for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END storage_v2_storagecontrol_projectintelligenceconfig_update]