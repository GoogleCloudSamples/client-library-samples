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

# [START securitycentermanagement_v1_securitycentermanagement_effectivesecurityhealthanalyticscustommodule_get]
import sys

import google.api_core.exceptions
from google.cloud import securitycentermanagement_v1

client = securitycentermanagement_v1.SecurityCenterManagementClient()


def get_effective_security_health_analytics_custom_module(
    location_id: str,
    project_id: str,
    effective_security_health_analytics_custom_module_id: str,
) -> None:
    """Retrieves an effective Security Health Analytics custom module.

    Args:
        location_id: The Google Cloud region or location for the resource (for example, 'global').
        project_id: The Google Cloud project ID.
        effective_security_health_analytics_custom_module_id: The ID of the effective Security Health Analytics custom module.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"effectiveSecurityHealthAnalyticsCustomModules/{effective_security_health_analytics_custom_module_id}"
    )

    request = securitycentermanagement_v1.GetEffectiveSecurityHealthAnalyticsCustomModuleRequest(
        name=name,
    )

    try:
        response = client.get_effective_security_health_analytics_custom_module(
            request=request
        )
        print(f"Retrieved custom module: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Enablement state: {response.enablement_state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Check that the resource exists and the ID is correct: "
            f"{e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetEffectiveSecurityHealthAnalyticsCustomModule request failed for module {effective_security_health_analytics_custom_module_id} in project {project_id} and location {location_id}: "
            f"{e}",
            file=sys.stderr,
        )


# [END securitycentermanagement_v1_securitycentermanagement_effectivesecurityhealthanalyticscustommodule_get]