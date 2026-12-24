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

# [START discoveryengine_v1beta_controlservice_control_update]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta
from google.protobuf import field_mask_pb2

client = discoveryengine_v1beta.ControlServiceClient()


def update_control(
    project_id: str, location_id: str, engine_id: str, control_id: str
) -> None:
    """Updates the display name of a Discovery Engine control.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID, such as 'global'.
        engine_id: The unique ID of the engine.
        control_id: The unique ID of the control to update. Must be 1-63 characters matching [a-z0-9-_].
    """
    control_name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/collections/default_collection/engines/{engine_id}/controls/{control_id}"
    )

    control = discoveryengine_v1beta.Control(
        name=control_name,
        display_name="Updated Control Display Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    request = discoveryengine_v1beta.UpdateControlRequest(
        control=control,
        update_mask=update_mask,
    )

    try:
        response = client.update_control(request=request)
        print(f"Updated control: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Solution type: {response.solution_type.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update control {control_id} in engine {engine_id} "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_controlservice_control_update]