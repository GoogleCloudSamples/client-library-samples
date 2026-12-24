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

# [START dialogflow_v3_pages_page_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.PagesClient()


def create_page(project_id: str, location_id: str, agent_id: str, flow_id: str) -> None:
    """Use the create_page method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the agent.
        agent_id: The server-generated ID of the Dialogflow CX agent, read from an existing agent.
        flow_id: The server-generated ID of the flow, read from an existing flow.
    """
    if location_id != "global":
        client = dialogflowcx_v3.PagesClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )
    else:
        client = dialogflowcx_v3.PagesClient()

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/flows/{flow_id}"
    page = dialogflowcx_v3.Page(display_name="order-status")

    request = dialogflowcx_v3.CreatePageRequest(
        parent=parent,
        page=page,
    )

    try:
        response = client.create_page(request=request)
        print(f"Created page: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the parent flow exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Specify a unique display name or verify the existing page: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreatePage request failed for flow {flow_id} in agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_pages_page_create]