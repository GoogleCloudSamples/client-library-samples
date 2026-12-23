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

# [START dialogflow_v3_testcases_testcase_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def get_test_case(project_id: str, location_id: str, agent_id: str, test_case_id: str) -> None:
    """Retrieves a Dialogflow CX test case.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located (for example, 'us-central1' or 'global').
        agent_id: The unique identifier of the Dialogflow CX agent (for example, '12345678-abcd-ef01-2345-6789abcdef01').
        test_case_id: The unique identifier of the Dialogflow CX test case (for example, '12345678-abcd-ef01-2345-6789abcdef01').
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3.TestCasesClient(client_options=client_options)

    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/testCases/{test_case_id}"

    request = dialogflowcx_v3.GetTestCaseRequest(
        name=name,
    )

    try:
        response = client.get_test_case(request=request)
        print(f"Creation time: {response.creation_time}")
        print(f"Display name: {response.display_name}")
        print(f"Test case name: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to get test case {test_case_id} in agent {agent_id} "
            f"(project={project_id}, location={location_id}): {err}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_testcases_testcase_get]