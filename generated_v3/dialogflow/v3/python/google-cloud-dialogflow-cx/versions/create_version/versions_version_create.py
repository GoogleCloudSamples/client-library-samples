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

# [START dialogflow_v3_versions_version_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def create_version(
    project_id: str, location_id: str, agent_id: str, flow_id: str
) -> None:
    """Creates a version for the specified Dialogflow CX flow.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent.
        flow_id: The server-generated ID of the flow (for example, '00000000-0000-0000-0000-000000000000' for default start flow or captured from an existing flow).
    """
    # Regional endpoints are required for non-global locations.
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3.VersionsClient(client_options=client_options)

    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/agents/{agent_id}/flows/{flow_id}"
    )
    version = dialogflowcx_v3.Version(
        display_name="v1.0.0",
        description="Example version description",
    )

    try:
        operation = client.create_version(parent=parent, version=version)
        print("Waiting for the operation to complete...")
        response = operation.result()

        print(f"Created version: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create version for project={project_id} "
            f"location={location_id} agent={agent_id} flow={flow_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_versions_version_create]