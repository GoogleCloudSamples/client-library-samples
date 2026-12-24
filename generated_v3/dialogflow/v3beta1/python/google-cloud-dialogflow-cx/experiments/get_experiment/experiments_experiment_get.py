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

# [START dialogflow_v3beta1_experiments_experiment_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.ExperimentsClient()


def get_experiment(
    project_id: str,
    location_id: str,
    agent_id: str,
    environment_id: str,
    experiment_id: str,
) -> None:
    """Retrieves the specified experiment from Dialogflow CX.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX resources
          are located (for example, 'us-central1' or 'global').
        agent_id: The server-generated ID of the Dialogflow CX agent.
        environment_id: The ID of the Dialogflow CX environment (for example,
          'draft' or an environment UUID).
        experiment_id: The server-generated ID of the experiment to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
        f"/environments/{environment_id}/experiments/{experiment_id}"
    )

    # Regional endpoints must match the location of the agent.
    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        experiments_client = dialogflowcx_v3beta1.ExperimentsClient(
            client_options={"api_endpoint": api_endpoint}
        )
    else:
        experiments_client = client

    request = dialogflowcx_v3beta1.GetExperimentRequest(name=name)

    try:
        response = experiments_client.get_experiment(request=request)
        print(f"Experiment retrieved: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get experiment '{experiment_id}' in project '{project_id}', "
            f"location '{location_id}', agent '{agent_id}', environment '{environment_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_experiments_experiment_get]