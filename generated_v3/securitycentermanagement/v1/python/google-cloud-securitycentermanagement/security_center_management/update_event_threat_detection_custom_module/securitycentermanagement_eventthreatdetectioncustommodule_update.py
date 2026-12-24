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

# [START securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_update]
import sys

import google.api_core.exceptions
from google.cloud import securitycentermanagement_v1
from google.protobuf import field_mask_pb2

client = securitycentermanagement_v1.SecurityCenterManagementClient()


def update_event_threat_detection_custom_module(
    project_id: str,
    location_id: str,
    event_threat_detection_custom_module_id: str,
) -> None:
    """Update an Event Threat Detection custom module.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global').
        event_threat_detection_custom_module_id: The server-generated ID of the Event Threat Detection custom module.
    """
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])
    event_threat_detection_custom_module = (
        securitycentermanagement_v1.EventThreatDetectionCustomModule(
            name=(
                f"projects/{project_id}/locations/{location_id}/"
                f"eventThreatDetectionCustomModules/{event_threat_detection_custom_module_id}"
            ),
            display_name="updated_custom_module_display_name",
        )
    )

    try:
        response = client.update_event_threat_detection_custom_module(
            event_threat_detection_custom_module=event_threat_detection_custom_module,
            update_mask=update_mask,
        )
        print(f"Updated custom module: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateEventThreatDetectionCustomModule request failed for module {event_threat_detection_custom_module_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_update]