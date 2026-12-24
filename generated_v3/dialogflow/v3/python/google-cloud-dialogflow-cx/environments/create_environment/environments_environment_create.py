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

# [START dialogflow_v3_environments_environment_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def create_environment(project_id: str, location_id: str, agent_id: str) -> None:
    """Create a Dialogflow CX environment for an agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the agent is located (for example, 'us-central1' or 'global').
        agent_id: The server-generated ID of the Dialogflow CX agent (for example, '12345678-1234-1234-1234-123456789abc').
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3.EnvironmentsClient(client_options=client_options)
    versions_client = dialogflowcx_v3.VersionsClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    start_flow = f"{parent}/flows/00000000-0000-0000-0000-000000000000"

    try:
        versions = list(versions_client.list_versions(parent=start_flow))
        if not versions:
            raise ValueError(
                f"No versions found for start flow {start_flow}"
            )
        environment = dialogflowcx_v3.Environment(
            display_name="Production Environment",
            description="Environment for production deployment",
            version_configs=[
                dialogflowcx_v3.Environment.VersionConfig(version=versions[0].name)
            ],
        )

        operation = client.create_environment(
            parent=parent,
            environment=environment,
        )
        # CreateEnvironment returns a long-running operation
        response = operation.result()
        print(f"Created environment: {response.name}")
        print(f"Description: {response.description}")
        print(f"Display name: {response.display_name}")
    except (google.api_core.exceptions.GoogleAPICallError, ValueError) as e:
        print(
            f"error: failed to create environment in project={project_id} location={location_id} agent={agent_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_environments_environment_create]