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

# [START securitycentermanagement_v1_securitycentermanagement_effectiveeventthreatdetectioncustommodule_get]
import sys

import google.api_core.exceptions
from google.cloud import securitycentermanagement_v1

client = securitycentermanagement_v1.SecurityCenterManagementClient()


def get_effective_event_threat_detection_custom_module(
    project_id: str,
    location_id: str,
    effective_event_threat_detection_custom_module_id: str,
) -> None:
    """Retrieves an effective Event Threat Detection custom module.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        effective_event_threat_detection_custom_module_id: The server-generated ID
          of the effective Event Threat Detection custom module to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"effectiveEventThreatDetectionCustomModules/{effective_event_threat_detection_custom_module_id}"
    )

    try:
        response = client.get_effective_event_threat_detection_custom_module(
            name=name
        )
        print(f"Retrieved effective module: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Enablement state: {response.enablement_state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            "Error: GetEffectiveEventThreatDetectionCustomModule request failed "
            f"for module {effective_event_threat_detection_custom_module_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END securitycentermanagement_v1_securitycentermanagement_effectiveeventthreatdetectioncustommodule_get]