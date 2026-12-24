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

# [START dialogflow_v3_environments_environment_delete]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.EnvironmentsClient()


def delete_environment(
    project_id: str, location_id: str, agent_id: str, environment_id: str
) -> None:
    """Deletes an environment from a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent. Read this from an existing Agent resource.
        environment_id: The server-generated ID of the custom environment to delete. Read this from an existing Environment resource.
    """
    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        active_client = dialogflowcx_v3.EnvironmentsClient(
            client_options={"api_endpoint": api_endpoint}
        )
    else:
        active_client = client

    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/environments/{environment_id}"

    request = dialogflowcx_v3.DeleteEnvironmentRequest(
        name=name,
    )

    try:
        active_client.delete_environment(request=request)
        print(f"Deleted environment: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the environment exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteEnvironment request failed for environment {environment_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_environments_environment_delete]