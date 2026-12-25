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

# [START dialogflow_v3beta1_testcases_calculate_coverage]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def calculate_coverage(project_id: str, location_id: str, agent_id: str) -> None:
    """Calculates test coverage for intents in a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID where the agent is hosted.
        agent_id: The server-generated ID of the agent, read from an existing agent resource.
    """
    client_options = (
        ClientOptions(api_endpoint=f"{location_id}-dialogflow.googleapis.com")
        if location_id != "global"
        else None
    )
    client = dialogflowcx_v3beta1.TestCasesClient(client_options=client_options)

    agent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    type = dialogflowcx_v3beta1.CalculateCoverageRequest.CoverageType.INTENT

    request = dialogflowcx_v3beta1.CalculateCoverageRequest(
        agent=agent,
        type_=type,
    )

    try:
        response = client.calculate_coverage(request=request)
        print(f"Coverage calculated for agent: {response.agent}")
        print(f"Intent coverage score: {response.intent_coverage.coverage_score}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the agent exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CalculateCoverage request failed for agent {agent_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_testcases_calculate_coverage]