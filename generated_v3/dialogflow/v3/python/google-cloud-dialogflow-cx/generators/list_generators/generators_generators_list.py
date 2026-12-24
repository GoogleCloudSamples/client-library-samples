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

# [START dialogflow_v3_generators_generators_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def list_generators(project_id: str, location_id: str, agent_id: str) -> None:
    """List generators for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
        agent_id: The ID of the Dialogflow CX agent (server-generated UUID).
    """
    client_options = None
    if location_id != "global":
        client_options = {
            "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
        }
    client = dialogflowcx_v3.GeneratorsClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    request = dialogflowcx_v3.ListGeneratorsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_generators(request=request)
        for generator in page_result:
            print(f"Generator display name: {generator.display_name}")
            print(f"Generator resource name: {generator.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list generators for project={project_id}, "
            f"location={location_id}, agent={agent_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_generators_generators_list]