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

# [START dialogflow_v3_pages_page_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3
from google.protobuf import field_mask_pb2

client = dialogflowcx_v3.PagesClient()


def update_page(
    project_id: str,
    location_id: str,
    agent_id: str,
    flow_id: str,
    page_id: str,
) -> None:
    """Use the update_page method to update an existing page.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dialogflow CX location ID.
        agent_id: The Dialogflow CX agent ID.
        flow_id: The Dialogflow CX flow ID.
        page_id: The Dialogflow CX page ID to update.
    """
    page_name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"flows/{flow_id}/pages/{page_id}"
    )

    page = dialogflowcx_v3.Page(
        name=page_name,
        display_name="example-updated-display-name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    pages_client = (
        dialogflowcx_v3.PagesClient(
            client_options={
                "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
            }
        )
        if location_id != "global"
        else client
    )

    try:
        response = pages_client.update_page(
            page=page,
            update_mask=update_mask,
        )
        print(f"Updated page: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Verify that the resource exists and the identifiers are correct: "
            f"{e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdatePage request failed for page {page_id} in flow "
            f"{flow_id}, agent {agent_id}, location {location_id}, project "
            f"{project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_pages_page_update]