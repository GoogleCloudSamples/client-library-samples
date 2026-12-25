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

# [START dialogflow_v3_pages_page_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.PagesClient()


def get_page(
    project_id: str,
    location_id: str,
    agent_id: str,
    flow_id: str,
    page_id: str,
) -> None:
    """Use the get_page method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where the Dialogflow CX agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent.
        flow_id: The server-generated ID of the flow containing the page.
        page_id: The server-generated ID of the page to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/flows/{flow_id}/pages/{page_id}"

    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    page_client = dialogflowcx_v3.PagesClient(client_options=client_options)

    request = dialogflowcx_v3.GetPageRequest(name=name)

    try:
        response = page_client.get_page(request=request)
        print(f"Retrieved page: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetPage request failed for page {page_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_pages_page_get]