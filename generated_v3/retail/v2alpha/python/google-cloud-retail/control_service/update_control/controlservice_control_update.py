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

# [START retail_v2alpha_controlservice_control_update]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha
from google.protobuf import field_mask_pb2

client = retail_v2alpha.ControlServiceClient()


def update_control(
    project_id: str, location_id: str, catalog_id: str, control_id: str
) -> None:
    """Use the update_control method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID, typically 'global'.
        catalog_id: The catalog ID, such as 'default_catalog'.
        control_id: The ID of the control to update. Must be 4-63 characters
          containing lowercase letters, numbers, hyphens, or underscores.
    """
    control = retail_v2alpha.Control(
        name=f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/controls/{control_id}",
        display_name="Updated Control Display Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_control(
            control=control,
            update_mask=update_mask,
        )
        print(f"Updated control: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateControl request failed for control {control_id} in project {project_id}, location {location_id}, catalog {catalog_id}: {e}",
            file=sys.stderr,
        )


# [END retail_v2alpha_controlservice_control_update]