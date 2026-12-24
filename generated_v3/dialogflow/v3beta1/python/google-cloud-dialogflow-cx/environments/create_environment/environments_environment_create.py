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

# [START dialogflow_v3beta1_environments_environment_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.EnvironmentsClient()


def create_environment(project_id: str, location_id: str, agent_id: str) -> None:
    """Create a Dialogflow CX environment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        agent_id: The ID of the Dialogflow CX Agent.
    """
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        env_client = dialogflowcx_v3beta1.EnvironmentsClient(client_options=client_options)
        versions_client = dialogflowcx_v3beta1.VersionsClient(client_options=client_options)
    else:
        env_client = client
        versions_client = dialogflowcx_v3beta1.VersionsClient()

    try:
        start_flow = f"{parent}/flows/00000000-0000-0000-0000-000000000000"
        versions = list(versions_client.list_versions(parent=start_flow))
        if not versions:
            raise ValueError(f"No versions found for start flow: {start_flow}")

        environment = dialogflowcx_v3beta1.Environment(
            display_name="example-environment",
            description="Example staging environment",
            version_configs=[
                dialogflowcx_v3beta1.Environment.VersionConfig(
                    version=versions[0].name,
                )
            ],
        )
        operation = env_client.create_environment(
            parent=parent,
            environment=environment,
        )
        response = operation.result()
        print(f"Created environment: {response.name}")
        print(f"Display Name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: create_environment failed for project={project_id}, "
            f"location={location_id}, agent={agent_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_environments_environment_create]