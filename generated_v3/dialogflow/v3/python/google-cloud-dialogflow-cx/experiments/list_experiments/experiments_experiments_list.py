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

# [START dialogflow_v3_experiments_experiments_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def list_experiments(
    project_id: str, location_id: str, agent_id: str, environment_id: str
) -> None:
    """List experiments in a Dialogflow CX environment.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the Dialogflow CX resources
          are located (for example, 'us-central1' or 'global').
        agent_id: The server-generated UUID of the Dialogflow CX agent (for
          example, '12345678-abcd-ef01-2345-6789abcdef01').
        environment_id: The server-generated ID or name of the Dialogflow CX
          environment (for example, 'draft' or an environment UUID).
    """
    client_options = None
    if location_id != "global":
        client_options = {
            "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
        }
    client = dialogflowcx_v3.ExperimentsClient(client_options=client_options)

    parent = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"environments/{environment_id}"
    )

    request = dialogflowcx_v3.ListExperimentsRequest(parent=parent)

    try:
        response = client.list_experiments(request=request)
        count = 0
        for experiment in response:
            count += 1
            print(f"Experiment name: {experiment.name}")
            print(f"Display name: {experiment.display_name}")
            print(f"State: {experiment.state}")
        if count == 0:
            print(f"No experiments found in environment: {parent}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to list experiments in project={project_id} "
            f"location={location_id} agent={agent_id} "
            f"environment={environment_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_experiments_experiments_list]