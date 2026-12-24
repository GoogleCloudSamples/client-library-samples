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

# [START securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_update]
import sys

import google.api_core.exceptions
from google.cloud import securitycentermanagement_v1
from google.protobuf import field_mask_pb2

client = securitycentermanagement_v1.SecurityCenterManagementClient()


def update_security_health_analytics_custom_module(
    project_id: str,
    location_id: str,
    security_health_analytics_custom_module_id: str,
) -> None:
    """Updates the enablement state of a Security Health Analytics custom module.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the Security Health Analytics custom module, such as 'global'.
        security_health_analytics_custom_module_id: The ID of the Security Health Analytics custom module to update.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"securityHealthAnalyticsCustomModules/{security_health_analytics_custom_module_id}"
    )

    security_health_analytics_custom_module = (
        securitycentermanagement_v1.SecurityHealthAnalyticsCustomModule(
            name=name,
            enablement_state=(
                securitycentermanagement_v1.SecurityHealthAnalyticsCustomModule.EnablementState.DISABLED
            ),
        )
    )
    update_mask = field_mask_pb2.FieldMask(paths=["enablement_state"])

    try:
        response = client.update_security_health_analytics_custom_module(
            security_health_analytics_custom_module=security_health_analytics_custom_module,
            update_mask=update_mask,
        )
        print(f"Updated custom module: {response.name}")
        print(f"Enablement state: {response.enablement_state.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Verify that the custom module exists and the identifiers are correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: UpdateSecurityHealthAnalyticsCustomModule failed for module {security_health_analytics_custom_module_id} "
            f"in location {location_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_update]