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

# [START dialogflow_v3beta1_experiments_experiment_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def create_experiment(
    project_id: str, location_id: str, agent_id: str, environment_id: str
) -> None:
    """Creates an experiment in Dialogflow CX.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: ID of the Agent (for example, 'example-agent-id').
        environment_id: ID of the Environment (for example, 'example-environment-id').
    """
    client_options = (
        {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        if location_id and location_id != "global"
        else None
    )
    client = dialogflowcx_v3beta1.ExperimentsClient(client_options=client_options)

    parent = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
        f"/environments/{environment_id}"
    )
    experiment = dialogflowcx_v3beta1.Experiment(
        display_name="example-experiment",
        description="Example experiment description",
    )

    try:
        response = client.create_experiment(
            parent=parent,
            experiment=experiment,
        )
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create experiment in project={project_id}, "
            f"location={location_id}, agent={agent_id}, environment={environment_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END dialogflow_v3beta1_experiments_experiment_create]