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

# [START dialogflow_v3beta1_testcases_run_test_case]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def run_test_case(
    project_id: str, location_id: str, agent_id: str, test_case_id: str
) -> None:
    """Runs a test case in Dialogflow CX.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is
          located, or 'global'.
        agent_id: The server-generated ID of the Dialogflow CX agent, captured
          from an existing agent.
        test_case_id: The server-generated ID of the test case, captured from
          an existing test case.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3beta1.TestCasesClient(client_options=client_options)

    name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"testCases/{test_case_id}"
    )

    request = dialogflowcx_v3beta1.RunTestCaseRequest(name=name)

    try:
        operation = client.run_test_case(request=request)
        response = operation.result()
        print(f"Test run completed: {response.result.name}")
        print(f"Test result: {response.result.test_result.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            "Error: RunTestCase request failed for test case "
            f"{test_case_id} in agent {agent_id}, location {location_id}, and "
            f"project {project_id}: {e}",
            file=sys.stderr,
        )


# [END dialogflow_v3beta1_testcases_run_test_case]