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

# [START dialogflow_v3beta1_testcases_testcase_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def create_test_case(project_id: str, location_id: str, agent_id: str) -> None:
    """Creates a test case for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where the Dialogflow CX
          agent is hosted (for example, 'global' or 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent (for
          example, '00000000-0000-0000-0000-000000000000').
    """
    client_options = (
        {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        if location_id != "global"
        else None
    )
    client = dialogflowcx_v3beta1.TestCasesClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    # Leave test_config and test_case_conversation_turns unset to evaluate
    # against the default start page of the default flow.
    test_case = dialogflowcx_v3beta1.TestCase(
        display_name="example-test-case",
    )

    request = dialogflowcx_v3beta1.CreateTestCaseRequest(
        parent=parent,
        test_case=test_case,
    )

    try:
        response = client.create_test_case(request=request)
        print(f"Created test case: {response.name}")
        print(f"Creation date: {response.creation_time}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to create test case for project_id={project_id!r}, "
            f"location_id={location_id!r}, agent_id={agent_id!r}: {err}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_testcases_testcase_create]