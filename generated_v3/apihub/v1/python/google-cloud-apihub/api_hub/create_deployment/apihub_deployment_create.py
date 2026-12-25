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

# [START apihub_v1_apihub_deployment_create]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1


def create_deployment(project_id: str, location_id: str, deployment_id: str) -> None:
    """Creates a deployment in API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the API Hub instance is located (for example, 'global' or 'us-central1').
        deployment_id: The ID to use for the deployment resource.
    """
    client = apihub_v1.ApiHubClient(transport="rest")

    parent = f"projects/{project_id}/locations/{location_id}"

    deployment_type_value = apihub_v1.Attribute.AllowedValue(id="apigee")
    enum_values = apihub_v1.AttributeValues.EnumAttributeValues(
        values=[deployment_type_value]
    )
    deployment_type = apihub_v1.AttributeValues(
        attribute=f"projects/{project_id}/locations/{location_id}/attributes/system-deployment-type",
        enum_values=enum_values,
    )

    deployment = apihub_v1.Deployment(
        display_name="Example API Deployment",
        resource_uri="organizations/example-org/environments/prod/apis/example-api",
        endpoints=["https://api.example.com/v1"],
        deployment_type=deployment_type,
    )

    try:
        response = client.create_deployment(
            parent=parent,
            deployment_id=deployment_id,
            deployment=deployment,
        )
        print(f"Created deployment: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Display name: {response.display_name}")
        print(f"Endpoints: {list(response.endpoints)}")
        print(f"Resource URI: {response.resource_uri}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create deployment '{deployment_id}' in project '{project_id}' location '{location_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_deployment_create]