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

# [START dialogflow_v3beta1_testcases_testcaseresults_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.TestCasesClient()


def list_test_case_results(
    project_id: str, location_id: str, agent_id: str, test_case_id: str
) -> None:
    """Lists test case results for a test case in Dialogflow CX.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent.
        test_case_id: The server-generated ID of the test case, or '-' to list results for all test cases.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"testCases/{test_case_id}"
    )

    client_to_use = client
    if location_id != "global":
        client_to_use = dialogflowcx_v3beta1.TestCasesClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )

    request = dialogflowcx_v3beta1.ListTestCaseResultsRequest(
        parent=parent,
    )

    try:
        response_pager = client_to_use.list_test_case_results(request=request)
        for result in response_pager:
            print(f"Test case result: {result.name}")
            print(f"Result status: {result.test_result.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the test case exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListTestCaseResults request failed for test case {test_case_id} "
            f"in agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_testcases_testcaseresults_list]