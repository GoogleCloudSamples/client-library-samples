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

# [START securitycentermanagement_v1_securitycentermanagement_effectivesecurityhealthanalyticscustommodules_list]
import sys

import google.api_core.exceptions
from google.cloud import securitycentermanagement_v1

client = securitycentermanagement_v1.SecurityCenterManagementClient()


def list_effective_security_health_analytics_custom_modules(
    project_id: str, location_id: str
) -> None:
    """Lists effective Security Health Analytics custom modules for a project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (for example, 'global' or
          'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = (
        securitycentermanagement_v1.ListEffectiveSecurityHealthAnalyticsCustomModulesRequest(
            parent=parent
        )
    )

    try:
        response = (
            client.list_effective_security_health_analytics_custom_modules(
                request=request
            )
        )
        for module in response:
            print(f"Module: {module.name}")
            print(f"Display Name: {module.display_name}")
            print(f"Enablement State: {module.enablement_state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent resource exists and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListEffectiveSecurityHealthAnalyticsCustomModules request failed for project {project_id} in location {location_id}: {e}",
            file=sys.stderr,
        )
# [END securitycentermanagement_v1_securitycentermanagement_effectivesecurityhealthanalyticscustommodules_list]