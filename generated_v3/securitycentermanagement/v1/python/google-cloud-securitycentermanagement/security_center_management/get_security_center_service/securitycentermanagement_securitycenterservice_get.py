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

# [START securitycentermanagement_v1_securitycentermanagement_securitycenterservice_get]
import sys

import google.api_core.exceptions
from google.cloud import securitycentermanagement_v1

client = securitycentermanagement_v1.SecurityCenterManagementClient()


def get_security_center_service(
    service_id: str, project_id: str, location_id: str
) -> None:
    """Use the get_security_center_service method

    Args:
        service_id: The Security Command Center service identifier. Valid values include 'container-threat-detection', 'event-threat-detection', 'security-health-analytics', 'vm-threat-detection', and 'web-security-scanner'.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (for example, 'global').
    """
    name = f"projects/{project_id}/locations/{location_id}/securityCenterServices/{service_id}"

    try:
        response = client.get_security_center_service(name=name)
        print(f"Retrieved service: {response.name}")
        print(f"Intended enablement state: {response.intended_enablement_state}")
        print(f"Effective enablement state: {response.effective_enablement_state}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetSecurityCenterService request failed for service {service_id} at location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END securitycentermanagement_v1_securitycentermanagement_securitycenterservice_get]