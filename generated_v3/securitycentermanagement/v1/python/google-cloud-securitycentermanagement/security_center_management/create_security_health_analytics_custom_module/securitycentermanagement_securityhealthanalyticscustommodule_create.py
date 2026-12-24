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

# [START securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_create]
import sys

import google.api_core.exceptions
from google.cloud import securitycentermanagement_v1


def create_security_health_analytics_custom_module(
    project_id: str, location_id: str
) -> None:
    """Creates a Security Health Analytics custom module.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the custom module (for example, 'global').
    """
    client = securitycentermanagement_v1.SecurityCenterManagementClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    custom_config = securitycentermanagement_v1.CustomConfig(
        predicate={"expression": "has(resource.diskEncryptionKey)"},
        resource_selector=securitycentermanagement_v1.CustomConfig.ResourceSelector(
            resource_types=["compute.googleapis.com/Disk"]
        ),
        severity=securitycentermanagement_v1.CustomConfig.Severity.HIGH,
        description="Detects unencrypted disks",
        recommendation="Enable customer-managed encryption keys",
    )

    security_health_analytics_custom_module = (
        securitycentermanagement_v1.SecurityHealthAnalyticsCustomModule(
            display_name="custom_disk_encryption_check",
            enablement_state=securitycentermanagement_v1.SecurityHealthAnalyticsCustomModule.EnablementState.ENABLED,
            custom_config=custom_config,
        )
    )

    try:
        response = client.create_security_health_analytics_custom_module(
            parent=parent,
            security_health_analytics_custom_module=security_health_analytics_custom_module,
        )
        print(f"Created Security Health Analytics custom module: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the custom module display name does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateSecurityHealthAnalyticsCustomModule request failed for project {project_id} in location {location_id}: {e}",
            file=sys.stderr,
        )
# [END securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_create]