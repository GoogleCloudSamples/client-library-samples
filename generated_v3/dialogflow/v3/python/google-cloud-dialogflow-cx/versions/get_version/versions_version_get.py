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

# [START dialogflow_v3_versions_version_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def get_version(
    project_id: str,
    location_id: str,
    agent_id: str,
    flow_id: str,
    version_id: str,
) -> None:
    """Retrieves a Dialogflow CX flow version.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: The ID of the Dialogflow CX Agent.
        flow_id: The ID of the Flow (for example, '00000000-0000-0000-0000-000000000000' for the default start flow).
        version_id: The server-generated ID of the Version, which is a self-increasing number (for example, '1').
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3.VersionsClient(client_options=client_options)

    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/flows/{flow_id}/versions/{version_id}"
    request = dialogflowcx_v3.GetVersionRequest(name=name)

    try:
        response = client.get_version(request=request)
        print(f"Create Time: {response.create_time}")
        print(f"Display Name: {response.display_name}")
        print(f"Resource ID: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get version {version_id} for agent {agent_id} flow {flow_id} in project {project_id} location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_versions_version_get]