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

# [START dialogflow_v3_testcases_testcase_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3
from google.protobuf import field_mask_pb2

client = dialogflowcx_v3.TestCasesClient()


def update_test_case(
    project_id: str, location_id: str, agent_id: str, test_case_id: str
) -> None:
    """Updates the display name of a test case in Dialogflow CX.

    Args:
        project_id: The Google Cloud project ID hosting the Dialogflow CX agent.
        location_id: The region or location identifier of the Dialogflow CX agent (for example, 'global' or 'us-central1').
        agent_id: The server-generated UUID of the Dialogflow CX agent.
        test_case_id: The server-generated UUID of the test case to update.
    """
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])
    test_case = dialogflowcx_v3.TestCase(
        name=f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/testCases/{test_case_id}",
        display_name="example-updated-test-case-name",
    )

    test_client = client
    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        test_client = dialogflowcx_v3.TestCasesClient(
            client_options={"api_endpoint": api_endpoint}
        )

    request = dialogflowcx_v3.UpdateTestCaseRequest(
        test_case=test_case,
        update_mask=update_mask,
    )

    try:
        response = test_client.update_test_case(request=request)
        print(f"Updated test case name: {response.name}")
        print(f"Updated display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update test case {test_case_id} in agent {agent_id} "
            f"(project_id={project_id}, location_id={location_id}): {error}",
            file=sys.stderr,
        )
        raise


# [END dialogflow_v3_testcases_testcase_update]