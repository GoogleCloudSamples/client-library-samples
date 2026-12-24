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

# [START securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_delete]
import sys

from google.api_core import exceptions
from google.api_core import retry
from google.cloud import securitycentermanagement_v1


def delete_event_threat_detection_custom_module(
    project_id: str,
    location_id: str,
    event_threat_detection_custom_module_id: str,
) -> None:
    """Deletes an Event Threat Detection custom module.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (for example, 'global').
        event_threat_detection_custom_module_id: The ID of the Event Threat Detection custom module to delete.
    """
    client = securitycentermanagement_v1.SecurityCenterManagementClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"eventThreatDetectionCustomModules/{event_threat_detection_custom_module_id}"
    )

    retry_policy = retry.Retry(
        predicate=retry.if_exception_type(
            exceptions.InternalServerError,
            exceptions.ServiceUnavailable,
        ),
        initial=1.0,
        maximum=10.0,
        multiplier=2.0,
        timeout=60.0,
    )

    try:
        client.delete_event_threat_detection_custom_module(
            name=name,
            retry=retry_policy,
        )
        print(f"Deleted Event Threat Detection custom module: {name}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteEventThreatDetectionCustomModule request failed for module "
            f"{event_threat_detection_custom_module_id} at location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_delete]