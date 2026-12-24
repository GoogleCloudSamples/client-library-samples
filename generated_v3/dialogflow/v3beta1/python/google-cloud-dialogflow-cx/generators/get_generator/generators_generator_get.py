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

# [START dialogflow_v3beta1_generators_generator_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def get_generator(project_id: str, location_id: str, agent_id: str, generator_id: str) -> None:
    """Retrieves the configuration of a specific generator.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region or location where the Dialogflow CX agent is hosted (for example, 'us-central1' or 'global').
        agent_id: The server-generated ID of the Dialogflow CX agent (for example, 'example-agent-id'). Read this from an existing agent or Dialogflow CX console.
        generator_id: The ID of the generator to retrieve (for example, 'example-generator-id'). Sourced from an existing generator.
    """
    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/generators/{generator_id}"

    # Dialogflow CX regional endpoints require the regional client options
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        generator_client = dialogflowcx_v3beta1.GeneratorsClient(client_options=client_options)
    else:
        generator_client = dialogflowcx_v3beta1.GeneratorsClient()

    request = dialogflowcx_v3beta1.GetGeneratorRequest(
        name=name,
    )

    try:
        response = generator_client.get_generator(request=request)
        print(f"Generator Name: {response.name}")
        print(f"Display Name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve generator (project_id={project_id}, location_id={location_id}, agent_id={agent_id}, generator_id={generator_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_generators_generator_get]