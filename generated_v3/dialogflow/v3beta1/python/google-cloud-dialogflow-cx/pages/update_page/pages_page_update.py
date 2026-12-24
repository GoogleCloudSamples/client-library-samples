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

# [START dialogflow_v3beta1_pages_page_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1
from google.protobuf import field_mask_pb2


def update_page(project_id: str, location_id: str, agent_id: str, flow_id: str, page_id: str) -> None:
    """Updates the display name of a Dialogflow CX page.

    Args:
        project_id: The Google Cloud project ID containing the Dialogflow CX agent.
        location_id: The region of the Dialogflow CX agent (for example, 'global' or 'us-central1').
        agent_id: The unique identifier of the Dialogflow CX agent.
        flow_id: The unique identifier of the flow containing the page.
        page_id: The unique identifier of the page to update.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3beta1.PagesClient(client_options=client_options)

    page_name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/flows/{flow_id}/pages/{page_id}"
    page = dialogflowcx_v3beta1.Page(
        name=page_name,
        display_name="example-updated-display-name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_page(page=page, update_mask=update_mask)
        print(f"Updated page: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update page (project_id={project_id}, location_id={location_id}, agent_id={agent_id}, flow_id={flow_id}, page_id={page_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_pages_page_update]