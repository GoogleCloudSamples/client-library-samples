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

# [START dialogflow_v3beta1_environments_environment_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def get_environment(
    project_id: str, location_id: str, agent_id: str, environment_id: str
) -> None:
    """Retrieves the specified Dialogflow CX environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is
            located.
        agent_id: The server-generated ID of the Dialogflow CX agent.
        environment_id: The server-generated ID of the Dialogflow CX environment.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3beta1.EnvironmentsClient(client_options=client_options)

    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/environments/{environment_id}"

    try:
        response = client.get_environment(name=name)
        print(f"Environment name: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the environment exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetEnvironment request failed for environment {environment_id} "
            f"in agent {agent_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_environments_environment_get]