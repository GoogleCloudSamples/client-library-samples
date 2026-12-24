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

# [START dialogflow_v3_generators_generator_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def create_generator(project_id: str, location_id: str, agent_id: str) -> None:
    """Creates a generator for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        agent_id: ID of the Agent (for example, 'example-agent-id')
    """
    api_endpoint = (
        "dialogflow.googleapis.com"
        if location_id == "global"
        else f"{location_id}-dialogflow.googleapis.com"
    )
    client = dialogflowcx_v3.GeneratorsClient(
        client_options={"api_endpoint": api_endpoint}
    )

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    generator = dialogflowcx_v3.Generator(
        display_name="example-generator",
        prompt_text=dialogflowcx_v3.Phrase(
            text="Summarize customer issue: $conversation"
        ),
    )

    try:
        response = client.create_generator(
            parent=parent,
            generator=generator,
        )
        print(f"Created generator: {response.name}")
        print(f"Display Name: {response.display_name}")
        if response.prompt_text:
            print(f"Prompt Text: {response.prompt_text.text}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to create generator (project_id={project_id}, location_id={location_id}, agent_id={agent_id}): {err}",
            file=sys.stderr,
        )
        raise


# [END dialogflow_v3_generators_generator_create]