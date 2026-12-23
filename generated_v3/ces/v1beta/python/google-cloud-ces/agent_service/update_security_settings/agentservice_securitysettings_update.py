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

# [START ces_v1beta_agentservice_securitysettings_update]
import sys

from google.api_core import exceptions
from google.cloud import ces_v1beta
from google.protobuf import field_mask_pb2


def update_security_settings(project_id: str, location_id: str) -> None:
    """Updates the security settings for Customer Engagement Suite.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the security settings.
    """
    client = ces_v1beta.AgentServiceClient(transport="rest")

    security_settings = ces_v1beta.SecuritySettings(
        name=f"projects/{project_id}/locations/{location_id}/securitySettings",
        endpoint_control_policy=ces_v1beta.EndpointControlPolicy(
            enforcement_scope=ces_v1beta.EndpointControlPolicy.EnforcementScope.ALWAYS,
            allowed_origins=["https://example.com"],
        ),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["endpoint_control_policy"])

    try:
        response = client.update_security_settings(
            security_settings=security_settings,
            update_mask=update_mask,
        )
        print(f"Updated security settings: {response.name}")
    except exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to update security settings for project={project_id} location={location_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_securitysettings_update]