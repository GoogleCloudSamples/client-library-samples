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

# [START dialogflow_v3_experiments_start_experiment]
import sys

from google.api_core import exceptions
from google.cloud import dialogflowcx_v3


def start_experiment(
    project_id: str,
    location_id: str,
    agent_id: str,
    environment_id: str,
    experiment_id: str,
) -> None:
    """Starts an existing Dialogflow CX experiment.

    Args:
        project_id: The Google Cloud project ID where the Dialogflow CX resources reside.
        location_id: The Google Cloud region where the Dialogflow CX resources reside.
        agent_id: The ID of the Dialogflow CX agent.
        environment_id: The ID of the Dialogflow CX environment.
        experiment_id: The ID of the experiment to start.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3.ExperimentsClient(client_options=client_options)

    name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"environments/{environment_id}/experiments/{experiment_id}"
    )

    request = dialogflowcx_v3.StartExperimentRequest(
        name=name,
    )

    try:
        response = client.start_experiment(request=request)
        print(f"Experiment started: {response.name}")
        print(f"Experiment state: {response.state.name}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.FailedPrecondition as e:
        print(
            f"Error: Verify that the resource is in DRAFT state before starting: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: StartExperiment request failed for experiment {experiment_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_experiments_start_experiment]