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

# [START dialogflow_v3beta1_experiments_start_experiment]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def start_experiment(
    project_id: str,
    location_id: str,
    agent_id: str,
    environment_id: str,
    experiment_id: str,
) -> None:
    """Starts an existing experiment in a Dialogflow CX environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the Dialogflow CX agent (for example, 'global' or 'us-central1').
        agent_id: The ID of the Dialogflow CX agent.
        environment_id: The ID of the environment within the Dialogflow CX agent.
        experiment_id: The ID of the experiment to start.
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3beta1.ExperimentsClient(client_options=client_options)

    name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"environments/{environment_id}/experiments/{experiment_id}"
    )

    request = dialogflowcx_v3beta1.StartExperimentRequest(name=name)

    try:
        response = client.start_experiment(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Start Time: {response.start_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to start experiment {experiment_id} in project {project_id}, "
            f"location {location_id}, agent {agent_id}, environment {environment_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_experiments_start_experiment]