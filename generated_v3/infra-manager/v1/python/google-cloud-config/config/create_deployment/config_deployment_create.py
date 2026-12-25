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

# [START infra_manager_v1_config_deployment_create]
import sys

from google.api_core import exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def create_deployment(
    project_id: str,
    location_id: str,
    deployment_id: str,
    service_account_id: str,
) -> None:
    """Creates a deployment using Infrastructure Manager.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        deployment_id: The unique identifier for the deployment (for example, 'example-deployment-id').
        service_account_id: The service account name used to actuate resources (for example, 'example-service-account').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    deployment = config_v1.Deployment(
        service_account=f"projects/{project_id}/serviceAccounts/{service_account_id}",
        terraform_blueprint=config_v1.TerraformBlueprint(
            gcs_source=f"gs://{project_id}-infra-manager-blueprint/terraform-config.zip"
        ),
    )

    try:
        # CreateDeployment is a long-running operation; wait for actuation to complete.
        operation = client.create_deployment(
            parent=parent,
            deployment_id=deployment_id,
            deployment=deployment,
        )
        response = operation.result()
        print(f"Created deployment: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Service account: {response.service_account}")
        print(f"State: {response.state.name}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create deployment {deployment_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END infra_manager_v1_config_deployment_create]