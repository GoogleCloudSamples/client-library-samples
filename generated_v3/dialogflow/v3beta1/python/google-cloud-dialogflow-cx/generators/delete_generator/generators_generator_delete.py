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

# [START dialogflow_v3beta1_generators_generator_delete]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def delete_generator(project_id: str, location_id: str, agent_id: str, generator_id: str) -> None:
    """Deletes a generator in Google Cloud Dialogflow CX.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID where the agent resides (for example, 'global' or 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX Agent (for example, a UUID string).
        generator_id: The server-generated ID of the Generator to delete.
    """
    api_endpoint = (
        "dialogflow.googleapis.com"
        if location_id == "global"
        else f"{location_id}-dialogflow.googleapis.com"
    )
    client = dialogflowcx_v3beta1.GeneratorsClient(
        client_options={"api_endpoint": api_endpoint}
    )
    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/generators/{generator_id}"

    request = dialogflowcx_v3beta1.DeleteGeneratorRequest(
        name=name,
    )

    try:
        client.delete_generator(request=request)
        print(f"Generator deleted: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: delete_generator failed for project_id={project_id}, "
            f"location_id={location_id}, agent_id={agent_id}, "
            f"generator_id={generator_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_generators_generator_delete]