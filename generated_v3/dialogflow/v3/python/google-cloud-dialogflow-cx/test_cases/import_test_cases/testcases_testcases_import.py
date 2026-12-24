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

# [START dialogflow_v3_testcases_import_test_cases]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def import_test_cases(
    project_id: str, location_id: str, agent_id: str, gcs_uri: str
) -> None:
    """Imports test cases into a Dialogflow CX agent from Cloud Storage.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        agent_id: ID of the Agent (for example, 'example-agent-id')
        gcs_uri: The Cloud Storage URI containing the test cases to import (for example, 'gs://example-bucket/cases.blob').
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3.TestCasesClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    request = dialogflowcx_v3.ImportTestCasesRequest(
        parent=parent,
        gcs_uri=gcs_uri,
    )

    try:
        # ImportTestCases is a long-running operation; wait for processing to finish.
        operation = client.import_test_cases(request=request)
        response = operation.result()

        print(f"Imported {len(response.names)} test case(s).")
        for test_case_name in response.names:
            print(f"Imported test case: {test_case_name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to import test cases for project={project_id}, "
            f"location={location_id}, agent={agent_id}, gcs_uri={gcs_uri}: {err}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_testcases_import_test_cases]