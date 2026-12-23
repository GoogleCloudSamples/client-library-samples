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

# [START dialogflow_v3beta1_pages_page_delete]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def delete_page(
    project_id: str,
    location_id: str,
    agent_id: str,
    flow_id: str,
    page_id: str,
) -> None:
    """Deletes a page in a Dialogflow CX flow.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID where the service is
          located (for example, 'global' or 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent. Read this
          from an existing Agent resource.
        flow_id: The server-generated ID of the flow containing the page (or
          '00000000-0000-0000-0000-000000000000' for the default start flow).
          Read this from an existing Flow resource.
        page_id: The server-generated ID of the page to delete. Read this from
          an existing Page resource or ListPages response.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3beta1.PagesClient(client_options=client_options)

    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/flows/{flow_id}/pages/{page_id}"

    request = dialogflowcx_v3beta1.DeletePageRequest(
        name=name,
    )

    try:
        client.delete_page(request=request)
        print(f"Deleted page: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeletePage request failed for page {page_id} in flow {flow_id}, agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_pages_page_delete]