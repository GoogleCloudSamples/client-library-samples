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

# [START dialogflow_v3beta1_testcases_testcase_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.TestCasesClient()


def get_test_case(
    project_id: str, location_id: str, agent_id: str, test_case_id: str
) -> None:
    """Use the get_test_case method.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located (for example, 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent.
        test_case_id: The server-generated ID of the test case.
    """
    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/testCases/{test_case_id}"

    # Regional endpoints require setting the API endpoint option.
    api_client = client
    if location_id != "global":
        api_client = dialogflowcx_v3beta1.TestCasesClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )

    request = dialogflowcx_v3beta1.GetTestCaseRequest(
        name=name,
    )

    try:
        response = api_client.get_test_case(request=request)
        print(f"Test case name: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetTestCase request failed for test case {test_case_id} "
            f"in agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_testcases_testcase_get]