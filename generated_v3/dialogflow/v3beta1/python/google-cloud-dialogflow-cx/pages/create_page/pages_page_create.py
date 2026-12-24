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

# [START dialogflow_v3beta1_pages_page_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def create_page(project_id: str, location_id: str, agent_id: str, flow_id: str) -> None:
    """Creates a page in a Dialogflow CX flow.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: The unique identifier of the Dialogflow CX Agent (server-generated UUID).
        flow_id: The unique identifier of the Flow within the agent (server-generated UUID or '00000000-0000-0000-0000-000000000000' for Default Start Flow).
    """
    api_endpoint = (
        "dialogflow.googleapis.com"
        if location_id == "global"
        else f"{location_id}-dialogflow.googleapis.com"
    )
    client = dialogflowcx_v3beta1.PagesClient(
        client_options={"api_endpoint": api_endpoint}
    )

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/flows/{flow_id}"
    page = dialogflowcx_v3beta1.Page(display_name="example-page")

    try:
        response = client.create_page(parent=parent, page=page)
        print(f"Created page: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: create_page failed for project_id={project_id} location_id={location_id} agent_id={agent_id} flow_id={flow_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_pages_page_create]