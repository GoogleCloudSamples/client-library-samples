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

# [START dialogflow_v3_experiments_experiment_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.ExperimentsClient()


def create_experiment(
    project_id: str, location_id: str, agent_id: str, environment_id: str
) -> None:
    """Creates a Dialogflow CX experiment in an environment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        agent_id: ID of the Agent (for example, 'example-agent-id')
        environment_id: ID of the Environment (for example, 'example-environment-id')
    """
    client_options = (
        {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        if location_id != "global"
        else None
    )
    client = dialogflowcx_v3.ExperimentsClient(client_options=client_options)

    parent = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
        f"/environments/{environment_id}"
    )
    experiment = dialogflowcx_v3.Experiment(
        display_name="example-experiment",
        description="Example experiment evaluating model performance",
    )

    try:
        response = client.create_experiment(
            parent=parent,
            experiment=experiment,
        )
        print(f"Created experiment: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the experiment does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the parent environment exists and identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateExperiment request failed for environment {environment_id} "
            f"in agent {agent_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_experiments_experiment_create]