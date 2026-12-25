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

# [START discoveryengine_v1_controlservice_control_update]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1
from google.protobuf import field_mask_pb2

client = discoveryengine_v1.ControlServiceClient()


def update_control(
    project_id: str, location_id: str, data_store_id: str, control_id: str
) -> None:
    """Updates a control in Discovery Engine.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID for Discovery Engine (for example, 'global').
        data_store_id: The ID of the parent DataStore.
        control_id: The ID of the Control to update.
    """
    control_name = (
        f"projects/{project_id}/locations/{location_id}/collections/"
        f"default_collection/dataStores/{data_store_id}/controls/{control_id}"
    )

    control = discoveryengine_v1.Control(
        name=control_name,
        display_name="Updated Control Display Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_control(
            control=control,
            update_mask=update_mask,
        )
        print(f"Updated control: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: update_control failed for project_id={project_id} "
            f"location_id={location_id} data_store_id={data_store_id} "
            f"control_id={control_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_controlservice_control_update]