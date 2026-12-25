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

# [START dialogflow_v3_testcases_calculate_coverage]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def calculate_coverage(project_id: str, location_id: str, agent_id: str) -> None:
    """Calculates coverage for test cases in a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Dialogflow CX agent is located (for example, 'us-central1' or 'global').
        agent_id: The unique identifier of the Dialogflow CX agent. This is a server-generated UUID; read it from an existing Agent resource (for example, '12345678-abcd-ef01-2345-6789abcdef01').
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3.TestCasesClient(client_options=client_options)

    agent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    coverage_type = dialogflowcx_v3.CalculateCoverageRequest.CoverageType.INTENT

    request = dialogflowcx_v3.CalculateCoverageRequest(
        agent=agent,
        type=coverage_type,
    )

    try:
        response = client.calculate_coverage(request=request)
        print(f"Coverage calculated for agent: {response.agent}")
        print(f"Intent coverage score: {response.intent_coverage.coverage_score}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to calculate coverage for project_id={project_id} location_id={location_id} agent_id={agent_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_testcases_calculate_coverage]