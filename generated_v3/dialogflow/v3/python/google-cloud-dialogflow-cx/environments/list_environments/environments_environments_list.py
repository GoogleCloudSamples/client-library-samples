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

# [START dialogflow_v3_environments_environments_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def list_environments(project_id: str, location_id: str, agent_id: str) -> None:
    """Lists environments for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX Agent (for example, '12345678-abcd-1234-abcd-1234567890ab').
    """
    client_options = (
        None
        if location_id == "global"
        else {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    )
    client = dialogflowcx_v3.EnvironmentsClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    request = dialogflowcx_v3.ListEnvironmentsRequest(
        parent=parent,
    )

    try:
        response = client.list_environments(request=request)
        for environment in response:
            print(f"Environment name: {environment.name}")
            print(f"Display name: {environment.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list environments for project_id={project_id}, "
            f"location_id={location_id}, agent_id={agent_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_environments_environments_list]