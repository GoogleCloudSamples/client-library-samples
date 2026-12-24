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

# [START dialogflow_v3_environments_lookup_environment_history]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.EnvironmentsClient()


def lookup_environment_history(
    project_id: str, location_id: str, agent_id: str, environment_id: str
) -> None:
    """Lookup the history of a Dialogflow CX environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located.
        agent_id: The ID of the Dialogflow CX agent.
        environment_id: The ID of the environment.
    """
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        environment_client = dialogflowcx_v3.EnvironmentsClient(
            client_options=client_options
        )
    else:
        environment_client = client

    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/agents/{agent_id}/environments/{environment_id}"
    )

    request = dialogflowcx_v3.LookupEnvironmentHistoryRequest(name=name)

    try:
        response = environment_client.lookup_environment_history(request=request)
        for environment in response:
            print(f"Environment name: {environment.name}")
            print(f"Update time: {environment.update_time}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: LookupEnvironmentHistory request failed for environment "
            f"{environment_id} in agent {agent_id}, location {location_id}, "
            f"project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_environments_lookup_environment_history]