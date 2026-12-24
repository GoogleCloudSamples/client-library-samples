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

# [START dialogflow_v3beta1_playbooks_import_playbook]
import sys

from google.api_core import exceptions
from google.cloud import dialogflowcx_v3beta1


def import_playbook(project_id: str, location_id: str, agent_id: str) -> None:
    """Imports a playbook into a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the agent is located.
        agent_id: The identifier of the agent.
    """
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    playbook_content = (
        b'{"displayName": "example-playbook", '
        b'"goal": "Help users with questions.", '
        b'"instruction": {"steps": [{"text": "Greet the user."}]}}'
    )

    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        playbooks_client = dialogflowcx_v3beta1.PlaybooksClient(
            client_options=client_options
        )
    else:
        playbooks_client = dialogflowcx_v3beta1.PlaybooksClient()

    request = dialogflowcx_v3beta1.ImportPlaybookRequest(
        parent=parent,
        playbook_content=playbook_content,
    )

    try:
        operation = playbooks_client.import_playbook(request=request)

        # Work around a service issue where the operation response returns
        # ImportFlowResponse instead of ImportPlaybookResponse.
        original_set_result = operation._set_result_from_operation

        def set_result() -> None:
            op = getattr(operation, "_operation", None) or getattr(
                operation, "operation", None
            )
            response_proto = getattr(op, "response", None)
            type_url = getattr(response_proto, "type_url", "")
            if "ImportFlowResponse" in type_url:
                operation._result_type = dialogflowcx_v3beta1.ImportFlowResponse
            try:
                original_set_result()
            except TypeError:
                operation._result_type = dialogflowcx_v3beta1.ImportFlowResponse
                original_set_result()

        operation._set_result_from_operation = set_result

        response = operation.result()
        imported_playbook = getattr(response, "playbook", None) or getattr(
            response, "flow", ""
        )
        print(f"Imported playbook: {imported_playbook}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the agent exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: ImportPlaybook request failed for agent {agent_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_playbooks_import_playbook]