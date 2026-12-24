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

# [START dialogflow_v3beta1_examples_example_delete]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def delete_example(
    project_id: str,
    location_id: str,
    agent_id: str,
    playbook_id: str,
    example_id: str,
) -> None:
    """Deletes a specified example from a Dialogflow CX playbook.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX resources are located.
        agent_id: The server-generated unique identifier of the Dialogflow CX Agent. Read this identifier from an existing Agent resource.
        playbook_id: The server-generated unique identifier of the Playbook. Read this identifier from an existing Playbook resource.
        example_id: The server-generated unique identifier of the Example to delete. Read this identifier from an existing Example resource.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3beta1.ExamplesClient(client_options=client_options)

    name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"playbooks/{playbook_id}/examples/{example_id}"
    )

    try:
        client.delete_example(name=name)
        print(f"Deleted example: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the identifier is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteExample request failed for example {example_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_examples_example_delete]