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

# [START dialogflow_v3_testcases_export_test_cases]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def export_test_cases(project_id: str, location_id: str, agent_id: str) -> None:
    """Export test cases for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region or location where the Dialogflow CX agent resides (for example, 'global' or 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent (for example, '00000000-0000-0000-0000-000000000000').
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3.TestCasesClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    # Export test cases inline in JSON format.
    request = dialogflowcx_v3.ExportTestCasesRequest(
        parent=parent,
        data_format=dialogflowcx_v3.ExportTestCasesRequest.DataFormat.JSON,
    )

    try:
        # ExportTestCases initiates a long-running operation.
        operation = client.export_test_cases(request=request)
        response = operation.result()

        if response.content:
            print(f"Exported test cases content size: {len(response.content)} bytes")
        elif response.gcs_uri:
            print(f"Test cases exported to: {response.gcs_uri}")
        else:
            print("Exported test cases content size: 0 bytes")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to export test cases for project_id={project_id} "
            f"location_id={location_id} agent_id={agent_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_testcases_export_test_cases]