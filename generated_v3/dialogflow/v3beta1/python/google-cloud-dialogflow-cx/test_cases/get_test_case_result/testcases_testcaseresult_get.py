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

# [START dialogflow_v3beta1_testcases_testcaseresult_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def get_test_case_result(
    project_id: str,
    location_id: str,
    agent_id: str,
    test_case_id: str,
    test_case_result_id: str,
) -> None:
    """Retrieves a Dialogflow CX test case result.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the Dialogflow CX
          agent (for example, 'global' or 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent.
        test_case_id: The server-generated ID of the test case.
        test_case_result_id: The server-generated ID of the test case result.
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {
            "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
        }
    client = dialogflowcx_v3beta1.TestCasesClient(client_options=client_options)

    name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"testCases/{test_case_id}/results/{test_case_result_id}"
    )

    request = dialogflowcx_v3beta1.GetTestCaseResultRequest(
        name=name,
    )

    try:
        response = client.get_test_case_result(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Environment: {response.environment}")
        print(f"Test result: {response.test_result.name}")
        print(f"Test time: {response.test_time}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to get test case result (project_id={project_id}, "
            f"location_id={location_id}, agent_id={agent_id}, "
            f"test_case_id={test_case_id}, "
            f"test_case_result_id={test_case_result_id}): {err}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_testcases_testcaseresult_get]