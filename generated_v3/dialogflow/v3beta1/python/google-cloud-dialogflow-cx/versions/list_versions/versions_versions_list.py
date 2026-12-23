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

# [START dialogflow_v3beta1_versions_versions_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def list_versions(
    project_id: str, location_id: str, agent_id: str, flow_id: str
) -> None:
    """Lists the versions of a specified flow.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX service is
          located (for example, 'global' or 'us-central1').
        agent_id: The unique identifier of the Dialogflow CX agent. This is a
          server-generated UUID (read from an existing agent, for example, via
          Agent service List or Get).
        flow_id: The unique identifier of the flow (for example,
          '00000000-0000-0000-0000-000000000000' for the default start flow, or
          a server-generated flow UUID).
    """
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/flows/{flow_id}"

    client_options = None
    if location_id != "global":
        client_options = {
            "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
        }

    client = dialogflowcx_v3beta1.VersionsClient(client_options=client_options)
    request = dialogflowcx_v3beta1.ListVersionsRequest(parent=parent)

    try:
        response = client.list_versions(request=request)
        for version in response:
            print(f"Version name: {version.name}")
            print(f"Display name: {version.display_name}")
            print(f"Create time: {version.create_time}")
            print(f"State: {version.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list versions for project={project_id} "
            f"location={location_id} agent={agent_id} flow={flow_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_versions_versions_list]