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

# [START securitycentermanagement_v1_securitycentermanagement_descendanteventthreatdetectioncustommodules_list]
import sys

import google.api_core.exceptions
from google.cloud import securitycentermanagement_v1

client = securitycentermanagement_v1.SecurityCenterManagementClient()


def list_descendant_event_threat_detection_custom_modules(
    project_id: str, location_id: str
) -> None:
    """Use the list_descendant_event_threat_detection_custom_modules method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (for example, 'global').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = (
        securitycentermanagement_v1.ListDescendantEventThreatDetectionCustomModulesRequest(
            parent=parent
        )
    )

    try:
        pager = client.list_descendant_event_threat_detection_custom_modules(
            request=request
        )
        for custom_module in pager:
            print(f"Custom module: {custom_module.name}")
            print(f"Display name: {custom_module.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Check that the parent resource exists and the project ID "
            f"and location ID are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            "Error: ListDescendantEventThreatDetectionCustomModules request failed "
            f"for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )


# [END securitycentermanagement_v1_securitycentermanagement_descendanteventthreatdetectioncustommodules_list]