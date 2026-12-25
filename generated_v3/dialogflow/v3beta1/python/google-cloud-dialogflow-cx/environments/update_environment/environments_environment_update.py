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

# [START dialogflow_v3beta1_environments_environment_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1
from google.protobuf import field_mask_pb2

client = dialogflowcx_v3beta1.EnvironmentsClient()


def update_environment(
    project_id: str, location_id: str, agent_id: str, environment_id: str
) -> None:
    """Updates an existing Dialogflow CX environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID of the Dialogflow CX agent.
        agent_id: The ID of the Dialogflow CX agent.
        environment_id: The ID of the Dialogflow CX environment to update.
    """
    if location_id != "global":
        client = dialogflowcx_v3beta1.EnvironmentsClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )
    else:
        client = dialogflowcx_v3beta1.EnvironmentsClient()

    update_mask = field_mask_pb2.FieldMask(paths=["description"])
    environment = dialogflowcx_v3beta1.Environment(
        name=f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/environments/{environment_id}",
        description="Updated description",
    )

    request = dialogflowcx_v3beta1.UpdateEnvironmentRequest(
        environment=environment,
        update_mask=update_mask,
    )

    try:
        operation = client.update_environment(request=request)
        response = operation.result()
        print(f"Updated environment: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the environment exists and that the project, location, agent, and environment IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateEnvironment request failed for environment {environment_id} in agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_environments_environment_update]