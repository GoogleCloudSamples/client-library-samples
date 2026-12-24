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

# [START dialogflow_v3beta1_generators_generator_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.GeneratorsClient()


def create_generator(project_id: str, location_id: str, agent_id: str) -> None:
    """Use the create_generator method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID where the Dialogflow CX agent is hosted.
        agent_id: The unique identifier of the Dialogflow CX agent.
    """
    client_options = None
    if location_id != "global":
        client_options = {
            "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
        }
    generators_client = (
        dialogflowcx_v3beta1.GeneratorsClient(client_options=client_options)
        if client_options
        else client
    )

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    generator = dialogflowcx_v3beta1.Generator(
        display_name="sentiment-analysis-generator",
        prompt_text=dialogflowcx_v3beta1.Phrase(
            text="Analyze customer sentiment: $conversation"
        ),
    )

    try:
        response = generators_client.create_generator(
            parent=parent,
            generator=generator,
        )
        print(f"Created generator: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check whether a generator with this configuration already exists in the agent: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the parent agent exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateGenerator request failed for agent {agent_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_generators_generator_create]