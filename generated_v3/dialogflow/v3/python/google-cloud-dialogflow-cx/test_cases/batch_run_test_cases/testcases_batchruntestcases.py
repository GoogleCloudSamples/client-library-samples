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

# [START dialogflow_v3_testcases_batch_run_test_cases]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def batch_run_test_cases(
    project_id: str, location_id: str, agent_id: str, test_case_id: str
) -> None:
    """Runs a batch of test cases for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent.
        test_case_id: The server-generated ID of the test case to run.
    """
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    test_cases = [
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/testCases/{test_case_id}"
    ]

    try:
        client_options = None
        if location_id != "global":
            client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        client = dialogflowcx_v3.TestCasesClient(client_options=client_options)

        request = dialogflowcx_v3.BatchRunTestCasesRequest(
            parent=parent,
            test_cases=test_cases,
        )
        operation = client.batch_run_test_cases(request=request)
        response = operation.result()

        print(f"Batch run completed. Results count: {len(response.results)}")
        for result in response.results:
            print(f"Test case result: {result.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the agent and test case exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: BatchRunTestCases request failed for test case {test_case_id} in agent {agent_id} (project {project_id}, location {location_id}): {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_testcases_batch_run_test_cases]