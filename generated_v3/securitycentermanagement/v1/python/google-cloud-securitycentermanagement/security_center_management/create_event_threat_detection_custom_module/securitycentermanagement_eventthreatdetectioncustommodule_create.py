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

# [START securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_create]
import sys

import google.api_core.exceptions
from google.cloud import securitycentermanagement_v1
from google.protobuf import struct_pb2

client = securitycentermanagement_v1.SecurityCenterManagementClient()


def create_event_threat_detection_custom_module(
    project_id: str, location_id: str
) -> None:
    """Use the create_event_threat_detection_custom_module method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the module will be created
          (for example, 'global').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    config = struct_pb2.Struct()
    config.update(
        {
            "metadata": {
                "severity": "HIGH",
                "description": "Custom detector for flagged IP addresses",
            },
            "ips": ["192.0.2.1"],
        }
    )

    event_threat_detection_custom_module = (
        securitycentermanagement_v1.EventThreatDetectionCustomModule(
            display_name="example_bad_ip_module",
            type_="CONFIGURABLE_BAD_IP",
            enablement_state=securitycentermanagement_v1.EventThreatDetectionCustomModule.EnablementState.ENABLED,
            config=config,
        )
    )

    try:
        response = client.create_event_threat_detection_custom_module(
            parent=parent,
            event_threat_detection_custom_module=event_threat_detection_custom_module,
        )
        print(f"Created Event Threat Detection custom module: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the custom module does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateEventThreatDetectionCustomModule request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )


# [END securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_create]