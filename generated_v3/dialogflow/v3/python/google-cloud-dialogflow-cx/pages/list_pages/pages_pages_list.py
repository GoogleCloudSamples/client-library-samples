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

# [START dialogflow_v3_pages_pages_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def list_pages(project_id: str, location_id: str, agent_id: str, flow_id: str) -> None:
    """Lists pages in a Dialogflow CX flow.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the service is located.
        agent_id: The server-generated ID of the agent.
        flow_id: The server-generated ID of the flow.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3.PagesClient(client_options=client_options)

    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/agents/{agent_id}/flows/{flow_id}"
    )

    request = dialogflowcx_v3.ListPagesRequest(
        parent=parent,
    )

    try:
        response = client.list_pages(request=request)

        print(f"Pages retrieved for flow: {flow_id}")
        for page in response:
            print(f"Page name: {page.name}, Display name: {page.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListPages request failed for flow {flow_id} in project {project_id} (location {location_id}): {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_pages_pages_list]