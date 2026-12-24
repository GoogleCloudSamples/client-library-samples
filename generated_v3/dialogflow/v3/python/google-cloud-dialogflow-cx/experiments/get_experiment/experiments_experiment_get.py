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

# [START dialogflow_v3_experiments_experiment_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.ExperimentsClient()


def get_experiment(
    project_id: str,
    location_id: str,
    agent_id: str,
    environment_id: str,
    experiment_id: str,
) -> None:
    """Use the get_experiment method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
        agent_id: The unique identifier of the Dialogflow CX agent.
        environment_id: The unique identifier of the environment, or 'draft' for the draft environment.
        experiment_id: The unique identifier of the experiment.
    """
    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        experiment_client = dialogflowcx_v3.ExperimentsClient(
            client_options={"api_endpoint": api_endpoint}
        )
    else:
        experiment_client = client

    name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"environments/{environment_id}/experiments/{experiment_id}"
    )

    request = dialogflowcx_v3.GetExperimentRequest(name=name)

    try:
        response = experiment_client.get_experiment(request=request)
        print(f"Experiment Name: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the experiment exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetExperiment request failed for experiment {experiment_id} in environment {environment_id}, agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_experiments_experiment_get]